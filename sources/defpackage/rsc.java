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
public final class rsc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public brc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        qsc qscVar = new qsc(getContext(), this.n, i);
        qscVar.a = str2;
        int M = pl.q.x - pl.M(120.0f);
        TextView textView = qscVar.c;
        StaticLayout c = u7b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        qscVar.b.setImageResource(i);
        hashMap.put(str2, qscVar);
        if (this.e) {
            this.b.add(qscVar);
            return;
        }
        this.f = true;
        addView(qscVar, j0f.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, pl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        qsc qscVar = (qsc) this.a.remove(str);
        this.n.m.remove(qscVar);
        if (qscVar != null) {
            if (this.e) {
                if (!this.b.remove(qscVar)) {
                    this.c.add(qscVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(qscVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = pl.M(16.0f);
        } else {
            i = 0;
        }
        return io9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
