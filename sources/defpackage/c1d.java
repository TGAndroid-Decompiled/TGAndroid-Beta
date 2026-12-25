package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.PhotoViewer;
public final class c1d {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final rq8 a;
    public rqb b;
    public String c;
    public boolean d;
    public jf1 e;
    public id8 f;
    public ArrayList g;
    public oqb h;
    public boolean i;
    public float j;
    public final l2b k = new l2b(this, (byte) 13);

    public c1d(rq8 rq8Var) {
        this.a = rq8Var;
    }

    public static String a(int i, qh7 qh7Var) {
        if (qh7Var != null && qh7Var.k != null) {
            return i + "|" + qh7.E0(qh7Var.k) + "|" + qh7Var.i1();
        }
        return null;
    }

    public static String b(qh7 qh7Var, long j) {
        if (d(qh7Var, j)) {
            String str = qh7Var.k.videoSpeechLanguage;
            String str2 = j + "|" + cq7.g1().getInt("videoCaptionsEpoch", 0) + "|";
            if (str != null && str.startsWith(str2)) {
                return str.substring(str2.length());
            }
            return null;
        }
        return null;
    }

    public static boolean c() {
        SharedPreferences g1 = cq7.g1();
        if (g1.getBoolean("asr_video_captions_explicit", false) && !g1.getBoolean("asr_video_captions", false)) {
            return false;
        }
        return true;
    }

    public static boolean d(qh7 qh7Var, long j) {
        if (qh7Var != null && qh7Var.k != null && j != 0 && qh7Var.i1() > 0 && !qh7Var.r1) {
            return true;
        }
        return false;
    }

    public static void e(int i, qh7 qh7Var, long j, String str) {
        if (d(qh7Var, j)) {
            String str2 = j + "|" + cq7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(qh7Var.k.videoSpeechLanguage)) {
                return;
            }
            qh7Var.k.videoSpeechLanguage = str2;
            qs7.a0(i).c2(qh7.E0(qh7Var.k), qh7Var.k);
        }
    }

    public static void g(boolean z) {
        cq7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (!z) {
            l.clear();
            tb2.d();
        }
    }

    public final void f(int r24, defpackage.pqb r25, defpackage.qh7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1d.f(int, pqb, qh7):void");
    }

    public final void h() {
        rqb rqbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (rqbVar = this.b) != null && rqbVar.f != null) {
            this.d = true;
            id8 id8Var = this.f;
            int i = -1;
            if (id8Var != null) {
                if (id8Var.getParent() == null) {
                    ys8 ys8Var = photoViewer.i0;
                    id8 id8Var2 = this.f;
                    it8 it8Var = photoViewer.l3;
                    if (it8Var != null) {
                        i = ys8Var.indexOfChild(it8Var);
                    }
                    ys8Var.addView(id8Var2, i, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                id8 id8Var3 = new id8(photoViewer.i0.getContext(), (byte) 1);
                this.f = id8Var3;
                id8Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(cn.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(2);
                this.f.setHyphenationFrequency(0);
                this.f.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                ys8 ys8Var2 = photoViewer.i0;
                id8 id8Var4 = this.f;
                it8 it8Var2 = photoViewer.l3;
                if (it8Var2 != null) {
                    i = ys8Var2.indexOfChild(it8Var2);
                }
                ys8Var2.addView(id8Var4, i, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            rqb rqbVar2 = this.b;
            this.j = 0.0f;
            k();
            Context context = this.f.getContext();
            ys8 ys8Var3 = photoViewer.i0;
            z6c z6cVar = photoViewer.z2;
            z63 z63Var = rqbVar2.f;
            if (z63Var == null) {
                t = "";
            } else {
                t = st3.t(z63Var.o());
            }
            jf1 jf1Var = new jf1(context, ys8Var3, z6cVar, t, new yvc(this, rqbVar2, (byte) 13));
            this.e = jf1Var;
            rqbVar2.t(0L, 0L, new xg8(this, jf1Var, rqbVar2, (byte) 21));
            id8 id8Var5 = this.f;
            l2b l2bVar = this.k;
            id8Var5.removeCallbacks(l2bVar);
            this.f.postOnAnimation(l2bVar);
        }
    }

    public final void i() {
        rqb rqbVar = this.b;
        if (rqbVar != null) {
            rqbVar.u();
        }
        jf1 jf1Var = this.e;
        if (jf1Var != null) {
            jf1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        id8 id8Var = this.f;
        if (id8Var != null) {
            id8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        rqb rqbVar = this.b;
        if (rqbVar != null && rqbVar.f != null) {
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
            i = cn.q.x;
        }
        float min = (Math.min(i - cn.M(32.0f), cn.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.j && min > 0.0f) {
            this.j = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            rqb rqbVar = this.b;
            if (rqbVar != null) {
                rqbVar.r(new gf1(textPaint, (byte) 2), min * 0.96f, 2);
            }
        }
    }
}
