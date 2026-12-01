package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class pp {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        bx2 bx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                bx2Var = new ax2(clipData, 3);
            } else {
                cx2 cx2Var = new cx2();
                cx2Var.b = clipData;
                cx2Var.c = (byte) 3;
                bx2Var = cx2Var;
            }
            imc.j(textView, bx2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        bx2 bx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            bx2Var = new ax2(clipData, 3);
        } else {
            cx2 cx2Var = new cx2();
            cx2Var.b = clipData;
            cx2Var.c = (byte) 3;
            bx2Var = cx2Var;
        }
        imc.j(view, bx2Var.build());
        return true;
    }
}
