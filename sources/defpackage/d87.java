package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class d87 {
    public b87 a;
    public b87 b;
    public b87 c;
    public nu1 d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final boolean s;
    public final boolean t;
    public boolean u;
    public tcd v;
    public URLSpan w;
    public qs1 x;

    public d87(boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.i = z;
        if (!z && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.s = z4;
        this.t = z3;
    }

    public static boolean a(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                Uri parse = Uri.parse(str);
                Uri parse2 = Uri.parse(str2);
                if (parse != parse2) {
                    if (parse != null && parse2 != null && parse.getHost() != null && parse.getHost().equalsIgnoreCase(parse2.getHost()) && parse.getPort() == parse2.getPort()) {
                        String path = parse.getPath();
                        String str3 = "";
                        if (path == null) {
                            path = "";
                        } else if (!path.endsWith("/")) {
                            path = path.concat("/");
                        }
                        String path2 = parse2.getPath();
                        if (path2 != null) {
                            if (path2.endsWith("/")) {
                                str3 = path2;
                            } else {
                                str3 = path2.concat("/");
                            }
                        }
                        if (path.equals(str3)) {
                            if (parse.getQuery() == null) {
                                if (parse2.getQuery() != null) {
                                    return false;
                                }
                                return true;
                            } else if (!parse.getQuery().equals(parse2.getQuery())) {
                                return false;
                            } else {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void b(z77 z77Var) {
        tcd tcdVar;
        this.w = null;
        if (z77Var != null) {
            CharSequence charSequence = z77Var.v;
            if ((charSequence instanceof Spanned) && (tcdVar = this.v) != null && tcdVar.url != null) {
                Spanned spanned = (Spanned) charSequence;
                URLSpan[] uRLSpanArr = (URLSpan[]) spanned.getSpans(0, spanned.length(), URLSpan.class);
                for (int i = 0; i < uRLSpanArr.length; i++) {
                    if (a(uRLSpanArr[i].getURL(), this.v.url)) {
                        this.w = uRLSpanArr[i];
                        return;
                    }
                }
            }
        }
    }

    public final boolean c() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        b87 b87Var = this.b;
        if (b87Var == null || (arrayList3 = b87Var.e) == null || arrayList3.isEmpty()) {
            b87 b87Var2 = this.a;
            if (b87Var2 == null || (arrayList2 = b87Var2.e) == null || arrayList2.isEmpty()) {
                b87 b87Var3 = this.c;
                if (b87Var3 != null && (arrayList = b87Var3.e) != null && !arrayList.isEmpty()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d(ArrayList arrayList, long j) {
        SparseBooleanArray sparseBooleanArray;
        long j2;
        long j3;
        jfc jfcVar;
        this.g = false;
        this.h = false;
        this.i = nth.B(j);
        this.j = false;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                z77 z77Var = (z77) arrayList.get(i);
                if (!TextUtils.isEmpty(z77Var.z)) {
                    this.g = true;
                }
                if (!this.i && (jfcVar = z77Var.k.fwd_from) != null && jfcVar.from_id == null && !arrayList2.contains(jfcVar.from_name)) {
                    arrayList2.add(jfcVar.from_name);
                }
            }
            Boolean bool = Boolean.TRUE;
            b87 b87Var = this.b;
            if (b87Var != null) {
                sparseBooleanArray = b87Var.g;
            } else {
                sparseBooleanArray = null;
            }
            b87 b87Var2 = new b87(this, bool, 0, arrayList, j, sparseBooleanArray);
            this.b = b87Var2;
            if (b87Var2.e.isEmpty()) {
                this.b = null;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                z77 z77Var2 = (z77) arrayList.get(i2);
                if (z77Var2.D3()) {
                    j3 = z77Var2.k.from_id.user_id;
                } else {
                    iqb O0 = gg7.w1(z77Var2.K1).O0(Long.valueOf(z77Var2.k.peer_id.channel_id));
                    if (gd2.T(O0) && O0.megagroup && z77Var2.y3()) {
                        j2 = z77Var2.k.fwd_from.from_id.channel_id;
                    } else {
                        j2 = z77Var2.k.peer_id.channel_id;
                    }
                    j3 = -j2;
                }
                if (!arrayList3.contains(Long.valueOf(j3))) {
                    arrayList3.add(Long.valueOf(j3));
                }
            }
            if (arrayList2.size() + arrayList3.size() > 1) {
                this.j = true;
                return;
            }
            return;
        }
        this.b = null;
    }

    public final void e(int i, tcd tcdVar, CharSequence charSequence, z77 z77Var, nu1 nu1Var, z77 z77Var2) {
        boolean z;
        CharSequence charSequence2;
        boolean z2;
        boolean z3;
        boolean z4;
        tcd tcdVar2;
        boolean z5;
        mfc mfcVar;
        fac facVar;
        mfc mfcVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        fac facVar2;
        int i2;
        int i3;
        float f;
        this.o = false;
        this.p = false;
        this.n = true;
        if (this.v != tcdVar) {
            z = true;
        } else {
            z = false;
        }
        this.v = tcdVar;
        String str = null;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            if (charSequence == null) {
                charSequence2 = "";
            } else {
                charSequence2 = charSequence;
            }
            b87 b87Var = this.c;
            if (b87Var != null && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (b87Var == null && z77Var2 != null && (facVar2 = z77Var2.k) != null) {
                this.r = facVar2.invert_media;
                mfc mfcVar3 = facVar2.media;
                if (mfcVar3 != null && mfcVar3.force_small_media) {
                    this.q = true;
                }
            }
            fac facVar3 = new fac();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(pm.q1(charSequence2))};
            ?? tLObject = new TLObject();
            facVar3.peer_id = tLObject;
            tLObject.user_id = zhf.h(i).e();
            ?? tLObject2 = new TLObject();
            facVar3.from_id = tLObject2;
            tLObject2.user_id = zhf.h(i).e();
            facVar3.entities = cw6.e0(i).Z(charSequenceArr, true, true);
            facVar3.message = charSequenceArr[0].toString();
            facVar3.invert_media = this.r;
            if (tcdVar != null) {
                facVar3.flags |= 512;
                mfc mfcVar4 = new mfc();
                facVar3.media = mfcVar4;
                mfcVar4.webpage = tcdVar;
                boolean z9 = this.q;
                mfcVar4.force_large_media = !z9;
                mfcVar4.force_small_media = z9;
                if (tcdVar.photo != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                this.o = z8;
                this.p = z77.Y4(tcdVar.document);
            } else {
                this.o = false;
            }
            facVar3.out = true;
            facVar3.unread = false;
            if (z77Var != null) {
                facVar3.replyMessage = z77Var.k;
                ihc ihcVar = new ihc();
                facVar3.reply_to = ihcVar;
                if (nu1Var != null) {
                    ihcVar.quote_text = nu1Var.i;
                    int i4 = ihcVar.flags;
                    ihcVar.flags = i4 | 64;
                    ArrayList<fec> arrayList = nu1Var.j;
                    ihcVar.quote_entities = arrayList;
                    if (arrayList != null) {
                        ihcVar.flags = i4 | 192;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            z77 z77Var3 = new z77(i, facVar3, true, false);
            b87 b87Var2 = new b87(this, bool, 2, zo6.t(z77Var3), z77.E0(z77Var3.k), null);
            this.c = b87Var2;
            if (b87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                z77 z77Var4 = (z77) this.c.e.get(0);
                CharSequence charSequence3 = z77Var4.v;
                if ((charSequence3 instanceof Spanned) && !TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = z77Var4.v;
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), URLSpan.class);
                    if (uRLSpanArr != null && uRLSpanArr.length > 1) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    this.n = z7;
                } else {
                    CharSequence charSequence5 = z77Var4.z;
                    if ((charSequence5 instanceof Spanned) && !TextUtils.isEmpty(charSequence5)) {
                        URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) z77Var4.v).getSpans(0, z77Var4.z.length(), URLSpan.class);
                        if (uRLSpanArr2 != null && uRLSpanArr2.length > 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        this.n = z3;
                    }
                }
                if (!z77Var4.G0 && !z77Var4.P2 && (z77.s1(z77Var4.k) instanceof ogc) && (z77.s1(z77Var4.k).webpage instanceof edd)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    tcdVar2 = z77.s1(z77Var4.k).webpage;
                } else {
                    tcdVar2 = null;
                }
                if (tcdVar2 != null) {
                    str = tcdVar2.type;
                }
                if (z4 && !z77Var4.J3() && tcdVar2 != null && ((tcdVar2.photo != null || z77.Y4(tcdVar2.document)) && ((!TextUtils.isEmpty(tcdVar2.description) || !TextUtils.isEmpty(tcdVar2.title)) && !z77Var4.E4() && !"telegram_megagroup".equals(str) && !"telegram_background".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_user".equals(str) && !"telegram_story".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.o = z5;
                if (z2 && z77Var2 != null && (facVar = z77Var2.k) != null && (mfcVar2 = facVar.media) != null) {
                    if (!mfcVar2.force_small_media && (!z77Var4.O3() || z77Var2.k.media.force_large_media)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    this.q = z6;
                } else if (z2) {
                    this.q = z77Var4.O3();
                }
                fac facVar4 = z77Var4.k;
                if (facVar4 != null && (mfcVar = facVar4.media) != null) {
                    boolean z10 = this.q;
                    mfcVar.force_large_media = !z10;
                    mfcVar.force_small_media = z10;
                }
            }
        }
        qs1 qs1Var = this.x;
        if (qs1Var != null) {
            d87 d87Var = qs1Var.d;
            int i5 = 0;
            while (true) {
                View[] viewArr = qs1Var.f.e;
                if (i5 < viewArr.length) {
                    View view = viewArr[i5];
                    if (view != null) {
                        s87 s87Var = (s87) view;
                        FrameLayout frameLayout = s87Var.J;
                        if (s87Var.a == 2) {
                            x87 x87Var = s87Var.L;
                            x87 x87Var2 = s87Var.K;
                            if (d87Var.n && !d87Var.o) {
                                i2 = 8;
                            } else {
                                i2 = 0;
                            }
                            frameLayout.setVisibility(i2);
                            int i6 = 4;
                            if (d87Var.p) {
                                i3 = 4;
                            } else {
                                i3 = 0;
                            }
                            x87Var2.setVisibility(i3);
                            if (d87Var.p) {
                                i6 = 0;
                            }
                            x87Var.setVisibility(i6);
                            ViewPropertyAnimator animate = frameLayout.animate();
                            if (d87Var.o) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            animate.alpha(f).start();
                            x87Var2.a(d87Var.q, true);
                            x87Var.a(d87Var.q, true);
                            s87Var.I.a(!d87Var.r, true);
                            s87Var.i();
                        }
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(z77 z77Var, u77 u77Var, long j, nu1 nu1Var) {
        z77 z77Var2;
        nu1 nu1Var2;
        boolean z;
        b87 b87Var;
        int i;
        if (!this.i && z77Var != null && (i = z77Var.D) != 10 && i != 11 && i != 22 && i != 21 && i != 18 && i != 25 && i != 16) {
            z77Var2 = z77Var;
            nu1Var2 = nu1Var;
        } else {
            z77Var2 = null;
            nu1Var2 = null;
        }
        if (z77Var2 != null && (z77Var2.g5() || z77Var2.t4() || z77Var2.D == 30)) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        if (z77Var2 == null && nu1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (u77Var != null) {
            b87Var = new b87(this, null, 1, u77Var.d, j, null);
            this.a = b87Var;
        } else {
            z77 z77Var3 = z77Var2;
            if (z77Var3 == null) {
                z77Var3 = nu1Var2.a;
            }
            b87Var = new b87(this, null, 1, zo6.t(z77Var3), j, null);
            this.a = b87Var;
        }
        if (!b87Var.e.isEmpty()) {
            this.d = nu1Var2;
            if (nu1Var2 != null) {
                this.e = nu1Var2.b;
                this.f = nu1Var2.c;
                return;
            }
            return;
        }
        this.a = null;
    }
}
