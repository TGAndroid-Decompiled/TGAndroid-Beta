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
public final class rtc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public bsc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        qtc qtcVar = new qtc(getContext(), this.n, i);
        qtcVar.a = str2;
        int M = bm.q.x - bm.M(120.0f);
        TextView textView = qtcVar.c;
        StaticLayout c = z8b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        qtcVar.b.setImageResource(i);
        hashMap.put(str2, qtcVar);
        if (this.e) {
            this.b.add(qtcVar);
            return;
        }
        this.f = true;
        addView(qtcVar, k1f.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, bm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        qtc qtcVar = (qtc) this.a.remove(str);
        this.n.m.remove(qtcVar);
        if (qtcVar != null) {
            if (this.e) {
                if (!this.b.remove(qtcVar)) {
                    this.c.add(qtcVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(qtcVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = bm.M(16.0f);
        } else {
            i = 0;
        }
        return op9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}
