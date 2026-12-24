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
public final class f8d extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public o6d n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        e8d e8dVar = new e8d(getContext(), this.n, i);
        e8dVar.a = str2;
        int M = cn.q.x - cn.M(120.0f);
        TextView textView = e8dVar.c;
        StaticLayout c = ekb.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        e8dVar.b.setImageResource(i);
        hashMap.put(str2, e8dVar);
        if (this.e) {
            this.b.add(e8dVar);
            return;
        }
        this.f = true;
        addView(e8dVar, mgf.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, cn.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        e8d e8dVar = (e8d) this.a.remove(str);
        this.n.m.remove(e8dVar);
        if (e8dVar != null) {
            if (this.e) {
                if (!this.b.remove(e8dVar)) {
                    this.c.add(e8dVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(e8dVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = cn.M(16.0f);
        } else {
            i = 0;
        }
        return dg9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
