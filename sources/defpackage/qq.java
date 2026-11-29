package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class qq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        dx2 dx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                dx2Var = new cx2(clipData, 3);
            } else {
                ex2 ex2Var = new ex2();
                ex2Var.b = clipData;
                ex2Var.c = (byte) 3;
                dx2Var = ex2Var;
            }
            lkc.j(textView, dx2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        dx2 dx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            dx2Var = new cx2(clipData, 3);
        } else {
            ex2 ex2Var = new ex2();
            ex2Var.b = clipData;
            ex2Var.c = (byte) 3;
            dx2Var = ex2Var;
        }
        lkc.j(view, dx2Var.build());
        return true;
    }
}
