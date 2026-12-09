package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class pq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        ey2 ey2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                ey2Var = new dy2(clipData, 3);
            } else {
                fy2 fy2Var = new fy2();
                fy2Var.b = clipData;
                fy2Var.c = (byte) 3;
                ey2Var = fy2Var;
            }
            aqc.j(textView, ey2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        ey2 ey2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            ey2Var = new dy2(clipData, 3);
        } else {
            fy2 fy2Var = new fy2();
            fy2Var.b = clipData;
            fy2Var.c = (byte) 3;
            ey2Var = fy2Var;
        }
        aqc.j(view, ey2Var.build());
        return true;
    }
}
