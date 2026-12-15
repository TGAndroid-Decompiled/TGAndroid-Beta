package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class vpc {
    public final kj8 a;
    public shb b;
    public String c;
    public boolean d;
    public ud1 e;
    public c68 f;
    public ArrayList g;
    public phb h;
    public boolean i;
    public float j;
    public final aua k = new aua(this, (byte) 12);

    public vpc(kj8 kj8Var) {
        this.a = kj8Var;
    }

    public static boolean a(ab7 ab7Var, long j) {
        if (ab7Var != null && ab7Var.k != null && j != 0 && ab7Var.f1() > 0 && !ab7Var.r1) {
            return true;
        }
        return false;
    }

    public final void b(int r21, defpackage.qhb r22, defpackage.ab7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vpc.b(int, qhb, ab7):void");
    }

    public final void c() {
        shb shbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (shbVar = this.b) != null && shbVar.f != null) {
            this.d = true;
            c68 c68Var = this.f;
            int i = -1;
            if (c68Var != null) {
                if (c68Var.getParent() == null) {
                    tl8 tl8Var = photoViewer.f0;
                    c68 c68Var2 = this.f;
                    dm8 dm8Var = photoViewer.i3;
                    if (dm8Var != null) {
                        i = tl8Var.indexOfChild(dm8Var);
                    }
                    tl8Var.addView(c68Var2, i, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                c68 c68Var3 = new c68(photoViewer.f0.getContext(), (byte) 1);
                this.f = c68Var3;
                c68Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(bm.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(2);
                this.f.setHyphenationFrequency(0);
                this.f.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                tl8 tl8Var2 = photoViewer.f0;
                c68 c68Var4 = this.f;
                dm8 dm8Var2 = photoViewer.i3;
                if (dm8Var2 != null) {
                    i = tl8Var2.indexOfChild(dm8Var2);
                }
                tl8Var2.addView(c68Var4, i, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            shb shbVar2 = this.b;
            this.j = 0.0f;
            f();
            Context context = this.f.getContext();
            tl8 tl8Var3 = photoViewer.f0;
            yxb yxbVar = photoViewer.w2;
            lp3 lp3Var = shbVar2.f;
            if (lp3Var == null) {
                t = "";
            } else {
                t = zp3.t(lp3Var.s());
            }
            ud1 ud1Var = new ud1(context, tl8Var3, yxbVar, t, new hlc(this, shbVar2, (byte) 13));
            this.e = ud1Var;
            shbVar2.n(0L, 0L, new bn9(this, ud1Var, shbVar2, (byte) 16));
            c68 c68Var5 = this.f;
            aua auaVar = this.k;
            c68Var5.removeCallbacks(auaVar);
            this.f.postOnAnimation(auaVar);
        }
    }

    public final void d() {
        shb shbVar = this.b;
        if (shbVar != null) {
            shbVar.o();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        c68 c68Var = this.f;
        if (c68Var != null) {
            c68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        shb shbVar = this.b;
        if (shbVar != null && shbVar.f != null) {
            if (this.d) {
                lj7.e1().edit().putBoolean("asr_video_captions", false).apply();
                d();
            } else {
                lj7.e1().edit().putBoolean("asr_video_captions", true).apply();
                c();
            }
            this.a.a();
        }
    }

    public final void f() {
        int i;
        PhotoViewer photoViewer = this.a.a;
        if (photoViewer.f0.getWidth() > 0) {
            i = photoViewer.f0.getWidth();
        } else {
            i = bm.q.x;
        }
        float min = (Math.min(i - bm.M(32.0f), bm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.j && min > 0.0f) {
            this.j = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            shb shbVar = this.b;
            if (shbVar != null) {
                shbVar.m(new rd1(textPaint, (byte) 1), min * 0.96f, 2);
            }
        }
    }
}
