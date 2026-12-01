package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
public final class cqc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public koc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        bqc bqcVar = new bqc(getContext(), this.n, i);
        bqcVar.a = str2;
        int M = gl.q.x - gl.M(120.0f);
        TextView textView = bqcVar.c;
        StaticLayout c = j5b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        bqcVar.b.setImageResource(i);
        hashMap.put(str2, bqcVar);
        if (this.e) {
            this.b.add(bqcVar);
            return;
        }
        this.f = true;
        addView(bqcVar, rxe.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, gl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        bqc bqcVar = (bqc) this.a.remove(str);
        this.n.m.remove(bqcVar);
        if (bqcVar != null) {
            if (this.e) {
                if (!this.b.remove(bqcVar)) {
                    this.c.add(bqcVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(bqcVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = gl.M(16.0f);
        } else {
            i = 0;
        }
        return jm9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
