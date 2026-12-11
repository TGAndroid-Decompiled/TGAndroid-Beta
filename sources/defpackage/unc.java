package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;
public final class unc {
    public final gi8 a;
    public zfb b;
    public String c;
    public boolean d;
    public rd1 e;
    public y48 f;
    public ArrayList g;
    public wfb h;
    public boolean i;
    public final osa j = new osa(this, (byte) 11);

    public unc(gi8 gi8Var) {
        this.a = gi8Var;
    }

    public final void a(int i, xfb xfbVar) {
        xfb xfbVar2;
        String e;
        zfb zfbVar;
        wo3 wo3Var;
        if (xfbVar != null && !DictationAsr.H(i)) {
            xfbVar2 = null;
        } else {
            xfbVar2 = xfbVar;
        }
        if (xfbVar2 == null) {
            e = null;
        } else {
            e = xfbVar2.e();
        }
        if (TextUtils.equals(e, this.c)) {
            return;
        }
        c();
        zfb zfbVar2 = this.b;
        if (zfbVar2 != null) {
            zfbVar2.c();
            this.b = null;
        }
        this.c = e;
        if (xfbVar2 != null) {
            zfb zfbVar3 = new zfb(xfbVar2, 0L, 0L, new hjc(this, r9, (byte) 12));
            this.b = zfbVar3;
            zfb[] zfbVarArr = {zfbVar3};
            if (zfbVar3.f != null && li7.e1().getBoolean("asr_video_captions", false) && (wo3Var = (zfbVar = this.b).f) != null && (DictationAsr.F((uo3) wo3Var.b) || DictationAsr.B((uo3) zfbVar.f.b))) {
                b();
            }
        }
        this.a.a();
    }

    public final void b() {
        zfb zfbVar;
        int i;
        String t;
        gi8 gi8Var = this.a;
        PhotoViewer photoViewer = gi8Var.a;
        if (!this.d && (zfbVar = this.b) != null && zfbVar.f != null) {
            this.d = true;
            y48 y48Var = this.f;
            int i2 = -1;
            if (y48Var != null) {
                if (y48Var.getParent() == null) {
                    qk8 qk8Var = photoViewer.f0;
                    y48 y48Var2 = this.f;
                    al8 al8Var = photoViewer.i3;
                    if (al8Var != null) {
                        i2 = qk8Var.indexOfChild(al8Var);
                    }
                    qk8Var.addView(y48Var2, i2, b1f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                y48 y48Var3 = new y48(photoViewer.f0.getContext(), (byte) 1);
                this.f = y48Var3;
                y48Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(am.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(0);
                this.f.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                qk8 qk8Var2 = photoViewer.f0;
                y48 y48Var4 = this.f;
                al8 al8Var2 = photoViewer.i3;
                if (al8Var2 != null) {
                    i2 = qk8Var2.indexOfChild(al8Var2);
                }
                qk8Var2.addView(y48Var4, i2, b1f.d(-2, -2.0f, 49, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            zfb zfbVar2 = this.b;
            zfbVar2.n = new cyb(gi8Var, (byte) 12);
            zfbVar2.d = 1;
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            if (photoViewer.f0.getWidth() > 0) {
                i = photoViewer.f0.getWidth();
            } else {
                i = am.q.x;
            }
            zfbVar2.u = new od1(textPaint, (byte) 1);
            zfbVar2.v = (((i - am.M(32.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight()) * 0.96f;
            Context context = this.f.getContext();
            qk8 qk8Var3 = photoViewer.f0;
            ewb ewbVar = photoViewer.w2;
            wo3 wo3Var = zfbVar2.f;
            if (wo3Var == null) {
                t = "";
            } else {
                t = kp3.t(wo3Var.t());
            }
            rd1 rd1Var = new rd1(context, qk8Var3, ewbVar, t, new hjc(this, zfbVar2, (byte) 13));
            this.e = rd1Var;
            zfbVar2.h(0L, 0L, new op9(this, rd1Var, zfbVar2, (byte) 15));
            y48 y48Var5 = this.f;
            osa osaVar = this.j;
            y48Var5.removeCallbacks(osaVar);
            this.f.postOnAnimation(osaVar);
        }
    }

    public final void c() {
        zfb zfbVar = this.b;
        if (zfbVar != null) {
            zfbVar.i();
        }
        rd1 rd1Var = this.e;
        if (rd1Var != null) {
            rd1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        y48 y48Var = this.f;
        if (y48Var != null) {
            y48Var.removeCallbacks(this.j);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void d() {
        zfb zfbVar = this.b;
        if (zfbVar != null && zfbVar.f != null) {
            if (this.d) {
                li7.e1().edit().putBoolean("asr_video_captions", false).apply();
                c();
            } else {
                li7.e1().edit().putBoolean("asr_video_captions", true).apply();
                b();
            }
            this.a.a();
        }
    }
}
