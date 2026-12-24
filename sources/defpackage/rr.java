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
        v03 v03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                v03Var = new u03(clipData, 3);
            } else {
                w03 w03Var = new w03();
                w03Var.b = clipData;
                w03Var.c = (byte) 3;
                v03Var = w03Var;
            }
            m4d.j(textView, v03Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        v03 v03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            v03Var = new u03(clipData, 3);
        } else {
            w03 w03Var = new w03();
            w03Var.b = clipData;
            w03Var.c = (byte) 3;
            v03Var = w03Var;
        }
        m4d.j(view, v03Var.build());
        return true;
    }
}
