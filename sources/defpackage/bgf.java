package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
public final class bgf {
    public static final LinkedHashSet o = new LinkedHashSet();
    public final vk8 a;
    public uhb b;
    public String c;
    public boolean d;
    public xd1 e;
    public b88 f;
    public ArrayList g;
    public qhb h;
    public String[] i;
    public xd1 j;
    public jaf k;
    public boolean l;
    public float m;
    public final oca n = new oca(this, (byte) 17);

    public bgf(vk8 vk8Var) {
        this.a = vk8Var;
    }

    public static String b(int i, dc7 dc7Var) {
        if (dc7Var != null && dc7Var.k != null) {
            return i + "|" + dc7.E0(dc7Var.k) + "|" + dc7Var.j1();
        }
        return null;
    }

    public static String d() {
        return LocalTranslate.i(mk7.g1().getString("asr_video_captions_translate", null));
    }

    public static String e(dc7 dc7Var, long j) {
        if (g(dc7Var, j)) {
            String str = dc7Var.k.videoSpeechLanguage;
            String str2 = j + "|" + mk7.g1().getInt("videoCaptionsEpoch", 0) + "|";
            if (str != null && str.startsWith(str2)) {
                return str.substring(str2.length());
            }
            return null;
        }
        return null;
    }

    public static boolean f() {
        SharedPreferences g1 = mk7.g1();
        if (g1.getBoolean("asr_video_captions_explicit", false) && !g1.getBoolean("asr_video_captions", false)) {
            return false;
        }
        return true;
    }

    public static boolean g(dc7 dc7Var, long j) {
        if (dc7Var != null && dc7Var.k != null && j != 0 && dc7Var.j1() > 0 && !dc7Var.r1) {
            return true;
        }
        return false;
    }

    public static void h(int i, dc7 dc7Var, long j, String str) {
        if (g(dc7Var, j)) {
            String str2 = j + "|" + mk7.g1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(dc7Var.k.videoSpeechLanguage)) {
                return;
            }
            dc7Var.k.videoSpeechLanguage = str2;
            cn7.c0(i).e2(dc7.E0(dc7Var.k), dc7Var.k);
        }
    }

    public static void i(String str) {
        String i = LocalTranslate.i(str);
        if (TextUtils.equals(i, d())) {
            return;
        }
        if (i == null) {
            mk7.g1().edit().remove("asr_video_captions_translate").apply();
        } else {
            mk7.g1().edit().putString("asr_video_captions_translate", i).apply();
        }
        n92.h();
    }

    public static void k(boolean z) {
        mk7.g1().edit().putBoolean("asr_video_captions", z).putBoolean("asr_video_captions_explicit", true).apply();
        if (!z) {
            o.clear();
            n92.f();
        }
    }

    public static String o(uhb uhbVar) {
        if (uhbVar != null && LocalTranslate.h()) {
            String d = d();
            String C = uhbVar.C();
            if (d != null && C != null && !d.equals(C) && qi6.b(qi6.o(C, d))) {
                return d;
            }
        }
        return null;
    }

    public final void a(boolean z) {
        String C;
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            String C2 = uhbVar.C();
            String d = d();
            uhb uhbVar2 = this.b;
            if (uhbVar2 == null) {
                C = null;
            } else {
                C = uhbVar2.C();
            }
            d = (d == null || d.equals(C)) ? null : null;
            if (LocalTranslate.h() && C2 != null && d != null) {
                String[] o2 = qi6.o(C2, d);
                boolean b = qi6.b(o2);
                uhb uhbVar3 = this.b;
                if (b) {
                    uhbVar3.y(d, true);
                    return;
                }
                uhbVar3.y(null, true);
                if (z && this.d && this.i == null) {
                    uhb uhbVar4 = this.b;
                    this.i = o2;
                    Context context = this.f.getContext();
                    PhotoViewer photoViewer = this.a.a;
                    xd1 xd1Var = new xd1(context, photoViewer.i0, photoViewer.z2, null, new zff(this, (byte) 0));
                    this.j = xd1Var;
                    String[] l = qi6.l(o2);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (String str : l) {
                        LocalTranslate.a(linkedHashSet, str);
                    }
                    if (linkedHashSet.isEmpty()) {
                        for (String str2 : o2) {
                            LocalTranslate.a(linkedHashSet, str2);
                        }
                    }
                    String c = LocalTranslate.c(linkedHashSet);
                    xd1Var.g = c;
                    i41 i41Var = (i41) xd1Var.i;
                    if (i41Var != null) {
                        i41Var.setMultilineTitle(c);
                    }
                    jaf jafVar = new jaf(this, o2, (byte) 18);
                    this.k = jafVar;
                    qi6.a(jafVar);
                    this.k.run();
                    qi6.g(o2, new wy6(this, o2, uhbVar4, (byte) 20));
                    return;
                }
                return;
            }
            this.b.y(null, true);
        }
    }

    public final void c() {
        this.i = null;
        jaf jafVar = this.k;
        if (jafVar != null) {
            qi6.m.remove(jafVar);
            this.k = null;
        }
        xd1 xd1Var = this.j;
        if (xd1Var != null) {
            xd1Var.b();
            this.j = null;
        }
    }

    public final void j(int r24, defpackage.rhb r25, defpackage.dc7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bgf.j(int, rhb, dc7):void");
    }

    public final void l() {
        uhb uhbVar;
        String s;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (uhbVar = this.b) != null && uhbVar.f != null) {
            this.d = true;
            b88 b88Var = this.f;
            int i = -1;
            if (b88Var != null) {
                if (b88Var.getParent() == null) {
                    bn8 bn8Var = photoViewer.i0;
                    b88 b88Var2 = this.f;
                    ln8 ln8Var = photoViewer.l3;
                    if (ln8Var != null) {
                        i = bn8Var.indexOfChild(ln8Var);
                    }
                    bn8Var.addView(b88Var2, i, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                b88 b88Var3 = new b88(photoViewer.i0.getContext(), (byte) 1);
                this.f = b88Var3;
                b88Var3.setEnabled(false);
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
                bn8 bn8Var2 = photoViewer.i0;
                b88 b88Var4 = this.f;
                ln8 ln8Var2 = photoViewer.l3;
                if (ln8Var2 != null) {
                    i = bn8Var2.indexOfChild(ln8Var2);
                }
                bn8Var2.addView(b88Var4, i, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            uhb uhbVar2 = this.b;
            this.m = 0.0f;
            p();
            Context context = this.f.getContext();
            bn8 bn8Var3 = photoViewer.i0;
            ule uleVar = photoViewer.z2;
            cl2 cl2Var = uhbVar2.f;
            if (cl2Var == null) {
                s = "";
            } else {
                s = nq3.s(cl2Var.o());
            }
            xd1 xd1Var = new xd1(context, bn8Var3, uleVar, s, new jaf(this, uhbVar2, (byte) 19));
            this.e = xd1Var;
            uhbVar2.z(0L, 0L, new cc7((Object) this, (Object) xd1Var, (Object) uhbVar2, false, (byte) 25));
            a(qi6.e());
            b88 b88Var5 = this.f;
            oca ocaVar = this.n;
            b88Var5.removeCallbacks(ocaVar);
            this.f.postOnAnimation(ocaVar);
        }
    }

    public final void m() {
        c();
        uhb uhbVar = this.b;
        if (uhbVar != null) {
            uhbVar.A();
        }
        xd1 xd1Var = this.e;
        if (xd1Var != null) {
            xd1Var.b();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        b88 b88Var = this.f;
        if (b88Var != null) {
            b88Var.removeCallbacks(this.n);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.l = false;
        }
    }

    public final void n() {
        uhb uhbVar = this.b;
        if (uhbVar != null && uhbVar.f != null) {
            if (this.d) {
                k(false);
                m();
            } else {
                k(true);
                l();
            }
            this.a.a();
        }
    }

    public final void p() {
        int i;
        PhotoViewer photoViewer = this.a.a;
        if (photoViewer.i0.getWidth() > 0) {
            i = photoViewer.i0.getWidth();
        } else {
            i = nm.q.x;
        }
        float min = (Math.min(i - nm.M(32.0f), nm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.m && min > 0.0f) {
            this.m = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            uhb uhbVar = this.b;
            if (uhbVar != null) {
                uhbVar.w(new ud1(textPaint, (byte) 2), min * 0.96f, 2);
            }
        }
    }
}
