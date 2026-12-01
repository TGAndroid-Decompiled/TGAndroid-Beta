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
public final class iqc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public roc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        hqc hqcVar = new hqc(getContext(), this.n, i);
        hqcVar.a = str2;
        int M = gl.q.x - gl.M(120.0f);
        TextView textView = hqcVar.c;
        StaticLayout c = n5b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        hqcVar.b.setImageResource(i);
        hashMap.put(str2, hqcVar);
        if (this.e) {
            this.b.add(hqcVar);
            return;
        }
        this.f = true;
        addView(hqcVar, vxe.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, gl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        hqc hqcVar = (hqc) this.a.remove(str);
        this.n.m.remove(hqcVar);
        if (hqcVar != null) {
            if (this.e) {
                if (!this.b.remove(hqcVar)) {
                    this.c.add(hqcVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(hqcVar);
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
        return nm9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
