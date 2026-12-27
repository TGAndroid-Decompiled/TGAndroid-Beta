package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.PhotoViewer;
public final class tle {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final mr8 a;
    public jrb b;
    public String c;
    public boolean d;
    public ff1 e;
    public de8 f;
    public ArrayList g;
    public grb h;
    public boolean i;
    public float j;
    public final d3b k = new d3b(this, (byte) 13);

    public tle(mr8 mr8Var) {
        this.a = mr8Var;
    }

    public static String a(int i, vh7 vh7Var) {
        if (vh7Var != null && vh7Var.k != null) {
            return i + "|" + vh7.E0(vh7Var.k) + "|" + vh7Var.i1();
        }
        return null;
    }

    public static String b(vh7 vh7Var, long j) {
        if (d(vh7Var, j)) {
            String str = vh7Var.k.videoSpeechLanguage;
            String str2 = j + "|" + kq7.g1().getInt("videoCaptionsEpoch", 0) + "|";
            if (str != null && str.startsWith(str2)) {
                return str.substring(str2.length());
            }
            return null;
        }
        return null;
    }

    public static boolean c() {
        SharedPreferences g1 = kq7.g1();
        if (g1.getBoolean("asr_video_captions_explicit", false) && !g1.getBoolean("asr_video_captions", false)) {
            return false;
        }
        return true;
    }

    public static boolean d(vh7 vh7Var, long j) {
        if (vh7Var != null && vh7Var.k != null && j != 0 && vh7Var.i1() > 0 && !vh7Var.r1) {
            return true;
        }
        return false;
    }

    public static void e(int i, vh7 vh7Var, long j, String str) {
        if (d(vh7Var, j)) {
            String str2 = j + "|" + kq7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(vh7Var.k.videoSpeechLanguage)) {
                return;
            }
            vh7Var.k.videoSpeechLanguage = str2;
            at7.b0(i).d2(vh7.E0(vh7Var.k), vh7Var.k);
        }
    }

    public static void g(boolean z) {
        kq7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (!z) {
            l.clear();
            nb2.d();
        }
    }

    public final void f(int r24, defpackage.hrb r25, defpackage.vh7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tle.f(int, hrb, vh7):void");
    }

    public final void h() {
        jrb jrbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (jrbVar = this.b) != null && jrbVar.f != null) {
            this.d = true;
            de8 de8Var = this.f;
            int i = -1;
            if (de8Var != null) {
                if (de8Var.getParent() == null) {
                    ut8 ut8Var = photoViewer.i0;
                    de8 de8Var2 = this.f;
                    eu8 eu8Var = photoViewer.l3;
                    if (eu8Var != null) {
                        i = ut8Var.indexOfChild(eu8Var);
                    }
                    ut8Var.addView(de8Var2, i, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                de8 de8Var3 = new de8(photoViewer.i0.getContext(), (byte) 1);
                this.f = de8Var3;
                de8Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(an.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(2);
                this.f.setHyphenationFrequency(0);
                this.f.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                ut8 ut8Var2 = photoViewer.i0;
                de8 de8Var4 = this.f;
                eu8 eu8Var2 = photoViewer.l3;
                if (eu8Var2 != null) {
                    i = ut8Var2.indexOfChild(eu8Var2);
                }
                ut8Var2.addView(de8Var4, i, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            jrb jrbVar2 = this.b;
            this.j = 0.0f;
            k();
            Context context = this.f.getContext();
            ut8 ut8Var3 = photoViewer.i0;
            krd krdVar = photoViewer.z2;
            t63 t63Var = jrbVar2.f;
            if (t63Var == null) {
                t = "";
            } else {
                t = nt3.t(t63Var.o());
            }
            ff1 ff1Var = new ff1(context, ut8Var3, krdVar, t, new mge(this, jrbVar2, (byte) 15));
            this.e = ff1Var;
            jrbVar2.t(0L, 0L, new sh8(this, ff1Var, jrbVar2, (byte) 21));
            de8 de8Var5 = this.f;
            d3b d3bVar = this.k;
            de8Var5.removeCallbacks(d3bVar);
            this.f.postOnAnimation(d3bVar);
        }
    }

    public final void i() {
        jrb jrbVar = this.b;
        if (jrbVar != null) {
            jrbVar.u();
        }
        ff1 ff1Var = this.e;
        if (ff1Var != null) {
            ff1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        de8 de8Var = this.f;
        if (de8Var != null) {
            de8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        jrb jrbVar = this.b;
        if (jrbVar != null && jrbVar.f != null) {
            if (this.d) {
                g(false);
                i();
            } else {
                g(true);
                h();
            }
            this.a.a();
        }
    }

    public final void k() {
        int i;
        PhotoViewer photoViewer = this.a.a;
        if (photoViewer.i0.getWidth() > 0) {
            i = photoViewer.i0.getWidth();
        } else {
            i = an.q.x;
        }
        float min = (Math.min(i - an.M(32.0f), an.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.j && min > 0.0f) {
            this.j = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            jrb jrbVar = this.b;
            if (jrbVar != null) {
                jrbVar.r(new cf1(textPaint, (byte) 2), min * 0.96f, 2);
            }
        }
    }
}
