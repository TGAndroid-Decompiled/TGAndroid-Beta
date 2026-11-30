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
public final class bpc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public jnc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        apc apcVar = new apc(getContext(), this.n, i);
        apcVar.a = str2;
        int M = hl.q.x - hl.M(120.0f);
        TextView textView = apcVar.c;
        StaticLayout c = i4b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        apcVar.b.setImageResource(i);
        hashMap.put(str2, apcVar);
        if (this.e) {
            this.b.add(apcVar);
            return;
        }
        this.f = true;
        addView(apcVar, rwe.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, hl.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        apc apcVar = (apc) this.a.remove(str);
        this.n.m.remove(apcVar);
        if (apcVar != null) {
            if (this.e) {
                if (!this.b.remove(apcVar)) {
                    this.c.add(apcVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(apcVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = hl.M(16.0f);
        } else {
            i = 0;
        }
        return jl9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
