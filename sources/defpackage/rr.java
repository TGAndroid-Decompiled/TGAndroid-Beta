package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class rr {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        t03 t03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                t03Var = new s03(clipData, 3);
            } else {
                u03 u03Var = new u03();
                u03Var.b = clipData;
                u03Var.c = (byte) 3;
                t03Var = u03Var;
            }
            b3d.j(textView, t03Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        t03 t03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            t03Var = new s03(clipData, 3);
        } else {
            u03 u03Var = new u03();
            u03Var.b = clipData;
            u03Var.c = (byte) 3;
            t03Var = u03Var;
        }
        b3d.j(view, t03Var.build());
        return true;
    }
}
