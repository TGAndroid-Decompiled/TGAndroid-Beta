package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.PhotoViewer;
public final class ftc {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final dl8 a;
    public wjb b;
    public String c;
    public boolean d;
    public rd1 e;
    public w78 f;
    public ArrayList g;
    public tjb h;
    public boolean i;
    public float j;
    public final uva k = new uva(this, (byte) 13);

    public ftc(dl8 dl8Var) {
        this.a = dl8Var;
    }

    public static String a(int i, fc7 fc7Var) {
        if (fc7Var != null && fc7Var.k != null) {
            return i + "|" + fc7.E0(fc7Var.k) + "|" + fc7Var.i1();
        }
        return null;
    }

    public static String b(fc7 fc7Var, long j) {
        if (d(fc7Var, j)) {
            String str = fc7Var.k.videoSpeechLanguage;
            String str2 = j + "|" + pk7.e1().getInt("videoCaptionsEpoch", 0) + "|";
            if (str != null && str.startsWith(str2)) {
                return str.substring(str2.length());
            }
            return null;
        }
        return null;
    }

    public static boolean c() {
        SharedPreferences e1 = pk7.e1();
        if (e1.getBoolean("asr_video_captions_explicit", false) && !e1.getBoolean("asr_video_captions", false)) {
            return false;
        }
        return true;
    }

    public static boolean d(fc7 fc7Var, long j) {
        if (fc7Var != null && fc7Var.k != null && j != 0 && fc7Var.i1() > 0 && !fc7Var.r1) {
            return true;
        }
        return false;
    }

    public static void e(int i, fc7 fc7Var, long j, String str) {
        if (d(fc7Var, j)) {
            String str2 = j + "|" + pk7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(fc7Var.k.videoSpeechLanguage)) {
                return;
            }
            fc7Var.k.videoSpeechLanguage = str2;
            en7.a0(i).c2(fc7.E0(fc7Var.k), fc7Var.k);
        }
    }

    public static void g(boolean z) {
        pk7.e1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (!z) {
            l.clear();
            q92.d();
        }
    }

    public final void f(int r24, defpackage.ujb r25, defpackage.fc7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ftc.f(int, ujb, fc7):void");
    }

    public final void h() {
        wjb wjbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (wjbVar = this.b) != null && wjbVar.f != null) {
            this.d = true;
            w78 w78Var = this.f;
            int i = -1;
            if (w78Var != null) {
                if (w78Var.getParent() == null) {
                    mn8 mn8Var = photoViewer.f0;
                    w78 w78Var2 = this.f;
                    wn8 wn8Var = photoViewer.i3;
                    if (wn8Var != null) {
                        i = mn8Var.indexOfChild(wn8Var);
                    }
                    mn8Var.addView(w78Var2, i, n6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                w78 w78Var3 = new w78(photoViewer.f0.getContext(), (byte) 1);
                this.f = w78Var3;
                w78Var3.setEnabled(false);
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
                mn8 mn8Var2 = photoViewer.f0;
                w78 w78Var4 = this.f;
                wn8 wn8Var2 = photoViewer.i3;
                if (wn8Var2 != null) {
                    i = mn8Var2.indexOfChild(wn8Var2);
                }
                mn8Var2.addView(w78Var4, i, n6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            wjb wjbVar2 = this.b;
            this.j = 0.0f;
            k();
            Context context = this.f.getContext();
            mn8 mn8Var3 = photoViewer.f0;
            k0c k0cVar = photoViewer.w2;
            ue3 ue3Var = wjbVar2.f;
            if (ue3Var == null) {
                t = "";
            } else {
                t = cq3.t(ue3Var.s());
            }
            rd1 rd1Var = new rd1(context, mn8Var3, k0cVar, t, new dtc(this, wjbVar2, (byte) 0));
            this.e = rd1Var;
            wjbVar2.t(0L, 0L, new on9(this, rd1Var, wjbVar2, false, (byte) 18));
            w78 w78Var5 = this.f;
            uva uvaVar = this.k;
            w78Var5.removeCallbacks(uvaVar);
            this.f.postOnAnimation(uvaVar);
        }
    }

    public final void i() {
        wjb wjbVar = this.b;
        if (wjbVar != null) {
            wjbVar.u();
        }
        rd1 rd1Var = this.e;
        if (rd1Var != null) {
            rd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        w78 w78Var = this.f;
        if (w78Var != null) {
            w78Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        wjb wjbVar = this.b;
        if (wjbVar != null && wjbVar.f != null) {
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
            wjb wjbVar = this.b;
            if (wjbVar != null) {
                wjbVar.r(new od1(textPaint, (byte) 2), min * 0.96f, 2);
            }
        }
    }
}
