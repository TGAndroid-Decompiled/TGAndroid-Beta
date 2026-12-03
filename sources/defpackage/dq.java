package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class dq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        vx2 vx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                vx2Var = new ux2(clipData, 3);
            } else {
                wx2 wx2Var = new wx2();
                wx2Var.b = clipData;
                wx2Var.c = (byte) 3;
                vx2Var = wx2Var;
            }
            knc.j(textView, vx2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        vx2 vx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            vx2Var = new ux2(clipData, 3);
        } else {
            wx2 wx2Var = new wx2();
            wx2Var.b = clipData;
            wx2Var.c = (byte) 3;
            vx2Var = wx2Var;
        }
        knc.j(view, vx2Var.build());
        return true;
    }
}
