package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.PhotoViewer;
public final class o2d {
    public static final LinkedHashSet l = new LinkedHashSet();
    public final rr8 a;
    public qrb b;
    public String c;
    public boolean d;
    public lf1 e;
    public ie8 f;
    public ArrayList g;
    public nrb h;
    public boolean i;
    public float j;
    public final l3b k = new l3b(this, (byte) 13);

    public o2d(rr8 rr8Var) {
        this.a = rr8Var;
    }

    public static String a(int i, fi7 fi7Var) {
        if (fi7Var != null && fi7Var.k != null) {
            return i + "|" + fi7.E0(fi7Var.k) + "|" + fi7Var.i1();
        }
        return null;
    }

    public static String b(fi7 fi7Var, long j) {
        if (d(fi7Var, j)) {
            String str = fi7Var.k.videoSpeechLanguage;
            String str2 = j + "|" + pq7.f1().getInt("videoCaptionsEpoch", 0) + "|";
            if (str != null && str.startsWith(str2)) {
                return str.substring(str2.length());
            }
            return null;
        }
        return null;
    }

    public static boolean c() {
        SharedPreferences f1 = pq7.f1();
        if (f1.getBoolean("asr_video_captions_explicit", false) && !f1.getBoolean("asr_video_captions", false)) {
            return false;
        }
        return true;
    }

    public static boolean d(fi7 fi7Var, long j) {
        if (fi7Var != null && fi7Var.k != null && j != 0 && fi7Var.i1() > 0 && !fi7Var.r1) {
            return true;
        }
        return false;
    }

    public static void e(int i, fi7 fi7Var, long j, String str) {
        if (d(fi7Var, j)) {
            String str2 = j + "|" + pq7.f1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(fi7Var.k.videoSpeechLanguage)) {
                return;
            }
            fi7Var.k.videoSpeechLanguage = str2;
            et7.a0(i).c2(fi7.E0(fi7Var.k), fi7Var.k);
        }
    }

    public static void g(boolean z) {
        pq7.f1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (!z) {
            l.clear();
            vb2.d();
        }
    }

    public final void f(int r24, defpackage.orb r25, defpackage.fi7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2d.f(int, orb, fi7):void");
    }

    public final void h() {
        qrb qrbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (qrbVar = this.b) != null && qrbVar.f != null) {
            this.d = true;
            ie8 ie8Var = this.f;
            int i = -1;
            if (ie8Var != null) {
                if (ie8Var.getParent() == null) {
                    yt8 yt8Var = photoViewer.i0;
                    ie8 ie8Var2 = this.f;
                    iu8 iu8Var = photoViewer.l3;
                    if (iu8Var != null) {
                        i = yt8Var.indexOfChild(iu8Var);
                    }
                    yt8Var.addView(ie8Var2, i, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                ie8 ie8Var3 = new ie8(photoViewer.i0.getContext(), (byte) 1);
                this.f = ie8Var3;
                ie8Var3.setEnabled(false);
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
                yt8 yt8Var2 = photoViewer.i0;
                ie8 ie8Var4 = this.f;
                iu8 iu8Var2 = photoViewer.l3;
                if (iu8Var2 != null) {
                    i = yt8Var2.indexOfChild(iu8Var2);
                }
                yt8Var2.addView(ie8Var4, i, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            qrb qrbVar2 = this.b;
            this.j = 0.0f;
            k();
            Context context = this.f.getContext();
            yt8 yt8Var3 = photoViewer.i0;
            h8c h8cVar = photoViewer.z2;
            b73 b73Var = qrbVar2.f;
            if (b73Var == null) {
                t = "";
            } else {
                t = ut3.t(b73Var.o());
            }
            lf1 lf1Var = new lf1(context, yt8Var3, h8cVar, t, new fxc(this, qrbVar2, (byte) 16));
            this.e = lf1Var;
            qrbVar2.t(0L, 0L, new xh8(this, lf1Var, qrbVar2, (byte) 21));
            ie8 ie8Var5 = this.f;
            l3b l3bVar = this.k;
            ie8Var5.removeCallbacks(l3bVar);
            this.f.postOnAnimation(l3bVar);
        }
    }

    public final void i() {
        qrb qrbVar = this.b;
        if (qrbVar != null) {
            qrbVar.u();
        }
        lf1 lf1Var = this.e;
        if (lf1Var != null) {
            lf1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        ie8 ie8Var = this.f;
        if (ie8Var != null) {
            ie8Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void j() {
        qrb qrbVar = this.b;
        if (qrbVar != null && qrbVar.f != null) {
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
            qrb qrbVar = this.b;
            if (qrbVar != null) {
                qrbVar.r(new if1(textPaint, (byte) 2), min * 0.96f, 2);
            }
        }
    }
}
