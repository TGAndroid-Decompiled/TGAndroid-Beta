package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class jnc {
    public final kh8 a;
    public jfb b;
    public String c;
    public boolean d;
    public md1 e;
    public b48 f;
    public ArrayList g;
    public gfb h;
    public boolean i;
    public final jra j = new jra(this, (byte) 12);

    public jnc(kh8 kh8Var) {
        this.a = kh8Var;
    }

    public final void a(int i, hfb hfbVar) {
        hfb hfbVar2;
        String e;
        jfb jfbVar;
        uo3 uo3Var;
        if (hfbVar != null && !DictationAsr.H(i)) {
            hfbVar2 = null;
        } else {
            hfbVar2 = hfbVar;
        }
        if (hfbVar2 == null) {
            e = null;
        } else {
            e = hfbVar2.e();
        }
        if (TextUtils.equals(e, this.c)) {
            return;
        }
        c();
        jfb jfbVar2 = this.b;
        if (jfbVar2 != null) {
            jfbVar2.c();
            this.b = null;
        }
        this.c = e;
        if (hfbVar2 != null) {
            jfb jfbVar3 = new jfb(hfbVar2, 0L, 0L, new bnc(this, r9, (byte) 2));
            this.b = jfbVar3;
            jfb[] jfbVarArr = {jfbVar3};
            if (jfbVar3.f != null && qh7.e1().getBoolean("asr_video_captions", false) && (uo3Var = (jfbVar = this.b).f) != null && (DictationAsr.F((so3) uo3Var.b) || DictationAsr.B((so3) jfbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        jfb jfbVar;
        int i;
        String t;
        kh8 kh8Var = this.a;
        PhotoViewer photoViewer = kh8Var.a;
        if (!this.d && (jfbVar = this.b) != null && jfbVar.f != null) {
            this.d = true;
            b48 b48Var = this.f;
            int i2 = -1;
            if (b48Var != null) {
                if (b48Var.getParent() == null) {
                    sj8 sj8Var = photoViewer.f0;
                    b48 b48Var2 = this.f;
                    ck8 ck8Var = photoViewer.i3;
                    if (ck8Var != null) {
                        i2 = sj8Var.indexOfChild(ck8Var);
                    }
                    sj8Var.addView(b48Var2, i2, n0f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                b48 b48Var3 = new b48(photoViewer.f0.getContext(), (byte) 1);
                this.f = b48Var3;
                b48Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(ul.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(0);
                this.f.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                sj8 sj8Var2 = photoViewer.f0;
                b48 b48Var4 = this.f;
                ck8 ck8Var2 = photoViewer.i3;
                if (ck8Var2 != null) {
                    i2 = sj8Var2.indexOfChild(ck8Var2);
                }
                sj8Var2.addView(b48Var4, i2, n0f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            jfb jfbVar2 = this.b;
            jfbVar2.n = new a1c(kh8Var, (byte) 10);
            jfbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = ul.q.x;
            }
            jfbVar2.u = new jd1(textPaint, (byte) 1);
            jfbVar2.v = (((i - ul.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            sj8 sj8Var3 = photoViewer.f0;
            nvb nvbVar = photoViewer.w2;
            uo3 uo3Var = jfbVar2.f;
            if (uo3Var == null) {
                t = "";
            } else {
                t = ip3.t(uo3Var.t());
            }
            md1 md1Var = new md1(context, sj8Var3, nvbVar, t, new bnc(this, jfbVar2, (byte) 3));
            this.e = md1Var;
            jfbVar2.h(0L, 0L, new ou9(this, md1Var, jfbVar2));
            b48 b48Var5 = this.f;
            jra jraVar = this.j;
            b48Var5.removeCallbacks(jraVar);
            this.f.postOnAnimation(jraVar);
        }
    }

    public final void c() {
        jfb jfbVar = this.b;
        if (jfbVar != null) {
            jfbVar.i();
        }
        md1 md1Var = this.e;
        if (md1Var != null) {
            md1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        b48 b48Var = this.f;
        if (b48Var != null) {
            b48Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        jfb jfbVar = this.b;
        if (jfbVar != null && jfbVar.f != null) {
            if (this.d) {
                qh7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                qh7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
