package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.PhotoViewer;
public final class ecf {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final dj8 a;
    public zfb b;
    public String c;
    public boolean d;
    public wd1 e;
    public j68 f;
    public ArrayList g;
    public wfb h;
    public boolean i;
    public float j;
    public final uaa k = new uaa(this, (byte) 17);

    public ecf(dj8 dj8Var) {
        this.a = dj8Var;
    }

    public static String a(int i, xa7 xa7Var) {
        if (xa7Var != null && xa7Var.k != null) {
            return i + "|" + xa7.E0(xa7Var.k) + "|" + xa7Var.j1();
        }
        return null;
    }

    public static String b(xa7 xa7Var, long j) {
        if (d(xa7Var, j)) {
            String str = xa7Var.k.videoSpeechLanguage;
            String str2 = j + "|" + gj7.g1().getInt("videoCaptionsEpoch", 0) + "|";
            if (str != null && str.startsWith(str2)) {
                return str.substring(str2.length());
            }
            return null;
        }
        return null;
    }

    public static boolean c() {
        SharedPreferences g1 = gj7.g1();
        if (g1.getBoolean("asr_video_captions_explicit", false) && !g1.getBoolean("asr_video_captions", false)) {
            return false;
        }
        return true;
    }

    public static boolean d(xa7 xa7Var, long j) {
        if (xa7Var != null && xa7Var.k != null && j != 0 && xa7Var.j1() > 0 && !xa7Var.r1) {
            return true;
        }
        return false;
    }

    public static void e(int i, xa7 xa7Var, long j, String str) {
        if (d(xa7Var, j)) {
            String str2 = j + "|" + gj7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(xa7Var.k.videoSpeechLanguage)) {
                return;
            }
            xa7Var.k.videoSpeechLanguage = str2;
            xl7.b0(i).d2(xa7.E0(xa7Var.k), xa7Var.k);
        }
    }

    public static void g(boolean z) {
        gj7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (!z) {
            l.clear();
            m92.d();
        }
    }

    public final void f(int r24, defpackage.xfb r25, defpackage.xa7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ecf.f(int, xfb, xa7):void");
    }

    public final void h() {
        zfb zfbVar;
        String r;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (zfbVar = this.b) != null && zfbVar.f != null) {
            this.d = true;
            j68 j68Var = this.f;
            int i = -1;
            if (j68Var != null) {
                if (j68Var.getParent() == null) {
                    jl8 jl8Var = photoViewer.i0;
                    j68 j68Var2 = this.f;
                    tl8 tl8Var = photoViewer.l3;
                    if (tl8Var != null) {
                        i = jl8Var.indexOfChild(tl8Var);
                    }
                    jl8Var.addView(j68Var2, i, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                j68 j68Var3 = new j68(photoViewer.i0.getContext(), (byte) 1);
                this.f = j68Var3;
                j68Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(nm.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(2);
                this.f.setHyphenationFrequency(0);
                this.f.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                jl8 jl8Var2 = photoViewer.i0;
                j68 j68Var4 = this.f;
                tl8 tl8Var2 = photoViewer.l3;
                if (tl8Var2 != null) {
                    i = jl8Var2.indexOfChild(tl8Var2);
                }
                jl8Var2.addView(j68Var4, i, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            zfb zfbVar2 = this.b;
            this.j = 0.0f;
            k();
            Context context = this.f.getContext();
            jl8 jl8Var3 = photoViewer.i0;
            wie wieVar = photoViewer.z2;
            bl2 bl2Var = zfbVar2.f;
            if (bl2Var == null) {
                r = "";
            } else {
                r = mq3.r(bl2Var.o());
            }
            wd1 wd1Var = new wd1(context, jl8Var3, wieVar, r, new g7f(this, zfbVar2, (byte) 12));
            this.e = wd1Var;
            zfbVar2.t(0L, 0L, new wa7((Object) this, (Object) wd1Var, (Object) zfbVar2, false, (byte) 25));
            j68 j68Var5 = this.f;
            uaa uaaVar = this.k;
            j68Var5.removeCallbacks(uaaVar);
            this.f.postOnAnimation(uaaVar);
        }
    }

    public final void i() {
        zfb zfbVar = this.b;
        if (zfbVar != null) {
            zfbVar.u();
        }
        wd1 wd1Var = this.e;
        if (wd1Var != null) {
            wd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        j68 j68Var = this.f;
        if (j68Var != null) {
            j68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        zfb zfbVar = this.b;
        if (zfbVar != null && zfbVar.f != null) {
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
            i = nm.q.x;
        }
        float min = (Math.min(i - nm.M(32.0f), nm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.j && min > 0.0f) {
            this.j = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            zfb zfbVar = this.b;
            if (zfbVar != null) {
                zfbVar.r(new td1(textPaint, (byte) 2), min * 0.96f, 2);
            }
        }
    }
}
