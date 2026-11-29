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
public final class doc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public mmc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        coc cocVar = new coc(getContext(), this.n, i);
        cocVar.a = str2;
        int L = hm.q.x - hm.L(120.0f);
        TextView textView = cocVar.c;
        StaticLayout c = i3b.c(str, textView.getPaint(), L, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, L, 10, true);
        if (c != null) {
            L = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                L = (int) Math.max(L, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(L);
        textView.setText(str);
        cocVar.b.setImageResource(i);
        hashMap.put(str2, cocVar);
        if (this.e) {
            this.b.add(cocVar);
            return;
        }
        this.f = true;
        addView(cocVar, dve.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, hm.L(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        coc cocVar = (coc) this.a.remove(str);
        this.n.m.remove(cocVar);
        if (cocVar != null) {
            if (this.e) {
                if (!this.b.remove(cocVar)) {
                    this.c.add(cocVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(cocVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = hm.L(16.0f);
        } else {
            i = 0;
        }
        return mk9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
