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
import org.telegram.tgnet.TLRPC;
public final class bb7 {
    public za7 a;
    public za7 b;
    public za7 c;
    public pv1 d;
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
    public j2d v;
    public URLSpan w;
    public mt1 x;

    public bb7(boolean z, boolean z2, boolean z3) {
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

    public final void b(xa7 xa7Var) {
        j2d j2dVar;
        this.w = null;
        if (xa7Var != null) {
            CharSequence charSequence = xa7Var.v;
            if ((charSequence instanceof Spanned) && (j2dVar = this.v) != null && j2dVar.url != null) {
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
        za7 za7Var = this.b;
        if (za7Var == null || (arrayList3 = za7Var.e) == null || arrayList3.isEmpty()) {
            za7 za7Var2 = this.a;
            if (za7Var2 == null || (arrayList2 = za7Var2.e) == null || arrayList2.isEmpty()) {
                za7 za7Var3 = this.c;
                if (za7Var3 != null && (arrayList = za7Var3.e) != null && !arrayList.isEmpty()) {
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
        hfc hfcVar;
        this.g = false;
        this.h = false;
        this.i = fj3.B(j);
        this.j = false;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                xa7 xa7Var = (xa7) arrayList.get(i);
                if (!TextUtils.isEmpty(xa7Var.z)) {
                    this.g = true;
                }
                if (!this.i && (hfcVar = xa7Var.k.fwd_from) != null && hfcVar.from_id == null && !arrayList2.contains(hfcVar.from_name)) {
                    arrayList2.add(hfcVar.from_name);
                }
            }
            Boolean bool = Boolean.TRUE;
            za7 za7Var = this.b;
            if (za7Var != null) {
                sparseBooleanArray = za7Var.g;
            } else {
                sparseBooleanArray = null;
            }
            za7 za7Var2 = new za7(this, bool, 0, arrayList, j, sparseBooleanArray);
            this.b = za7Var2;
            if (za7Var2.e.isEmpty()) {
                this.b = null;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xa7 xa7Var2 = (xa7) arrayList.get(i2);
                if (xa7Var2.C3()) {
                    j3 = xa7Var2.k.from_id.user_id;
                } else {
                    tub O0 = gj7.w1(xa7Var2.K1).O0(Long.valueOf(xa7Var2.k.peer_id.channel_id));
                    if (pe2.T(O0) && O0.megagroup && xa7Var2.x3()) {
                        j2 = xa7Var2.k.fwd_from.from_id.channel_id;
                    } else {
                        j2 = xa7Var2.k.peer_id.channel_id;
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

    public final void e(int i, j2d j2dVar, CharSequence charSequence, xa7 xa7Var, pv1 pv1Var, xa7 xa7Var2) {
        boolean z;
        CharSequence charSequence2;
        boolean z2;
        boolean z3;
        boolean z4;
        j2d j2dVar2;
        boolean z5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.Message message2;
        int i2;
        int i3;
        float f;
        this.o = false;
        this.p = false;
        this.n = true;
        if (this.v != j2dVar) {
            z = true;
        } else {
            z = false;
        }
        this.v = j2dVar;
        String str = null;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            if (charSequence == null) {
                charSequence2 = "";
            } else {
                charSequence2 = charSequence;
            }
            za7 za7Var = this.c;
            if (za7Var != null && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (za7Var == null && xa7Var2 != null && (message2 = xa7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(nm.q1(charSequence2))};
            ?? tLObject = new TLObject();
            tL_message.peer_id = tLObject;
            tLObject.user_id = b6f.h(i).e();
            ?? tLObject2 = new TLObject();
            tL_message.from_id = tLObject2;
            tLObject2.user_id = b6f.h(i).e();
            tL_message.entities = sy6.e0(i).Z(charSequenceArr, true, true);
            tL_message.message = charSequenceArr[0].toString();
            tL_message.invert_media = this.r;
            if (j2dVar != null) {
                tL_message.flags |= 512;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_message.media = tL_messageMediaWebPage;
                tL_messageMediaWebPage.webpage = j2dVar;
                boolean z9 = this.q;
                tL_messageMediaWebPage.force_large_media = !z9;
                tL_messageMediaWebPage.force_small_media = z9;
                if (j2dVar.photo != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                this.o = z8;
                this.p = xa7.X4(j2dVar.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (xa7Var != null) {
                tL_message.replyMessage = xa7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (pv1Var != null) {
                    tL_messageReplyHeader.quote_text = pv1Var.i;
                    int i4 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i4 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = pv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i4 | 192;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            xa7 xa7Var3 = new xa7(i, tL_message, true, false);
            za7 za7Var2 = new za7(this, bool, 2, ss6.t(xa7Var3), xa7.E0(xa7Var3.k), null);
            this.c = za7Var2;
            if (za7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                xa7 xa7Var4 = (xa7) this.c.e.get(0);
                CharSequence charSequence3 = xa7Var4.v;
                if ((charSequence3 instanceof Spanned) && !TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = xa7Var4.v;
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), URLSpan.class);
                    if (uRLSpanArr != null && uRLSpanArr.length > 1) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    this.n = z7;
                } else {
                    CharSequence charSequence5 = xa7Var4.z;
                    if ((charSequence5 instanceof Spanned) && !TextUtils.isEmpty(charSequence5)) {
                        URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) xa7Var4.v).getSpans(0, xa7Var4.z.length(), URLSpan.class);
                        if (uRLSpanArr2 != null && uRLSpanArr2.length > 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        this.n = z3;
                    }
                }
                if (!xa7Var4.G0 && !xa7Var4.O2 && (xa7.s1(xa7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (xa7.s1(xa7Var4.k).webpage instanceof k2d)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    j2dVar2 = xa7.s1(xa7Var4.k).webpage;
                } else {
                    j2dVar2 = null;
                }
                if (j2dVar2 != null) {
                    str = j2dVar2.type;
                }
                if (z4 && !xa7Var4.I3() && j2dVar2 != null && ((j2dVar2.photo != null || xa7.X4(j2dVar2.document)) && ((!TextUtils.isEmpty(j2dVar2.description) || !TextUtils.isEmpty(j2dVar2.title)) && !xa7Var4.D4() && !"telegram_megagroup".equals(str) && !"telegram_background".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_user".equals(str) && !"telegram_story".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.o = z5;
                if (z2 && xa7Var2 != null && (message = xa7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    if (!messageMedia2.force_small_media && (!xa7Var4.N3() || xa7Var2.k.media.force_large_media)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    this.q = z6;
                } else if (z2) {
                    this.q = xa7Var4.N3();
                }
                TLRPC.Message message3 = xa7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z10 = this.q;
                    messageMedia.force_large_media = !z10;
                    messageMedia.force_small_media = z10;
                }
            }
        }
        mt1 mt1Var = this.x;
        if (mt1Var != null) {
            bb7 bb7Var = mt1Var.d;
            int i5 = 0;
            while (true) {
                View[] viewArr = mt1Var.f.e;
                if (i5 < viewArr.length) {
                    View view = viewArr[i5];
                    if (view != null) {
                        qb7 qb7Var = (qb7) view;
                        FrameLayout frameLayout = qb7Var.J;
                        if (qb7Var.a == 2) {
                            vb7 vb7Var = qb7Var.L;
                            vb7 vb7Var2 = qb7Var.K;
                            if (bb7Var.n && !bb7Var.o) {
                                i2 = 8;
                            } else {
                                i2 = 0;
                            }
                            frameLayout.setVisibility(i2);
                            int i6 = 4;
                            if (bb7Var.p) {
                                i3 = 4;
                            } else {
                                i3 = 0;
                            }
                            vb7Var2.setVisibility(i3);
                            if (bb7Var.p) {
                                i6 = 0;
                            }
                            vb7Var.setVisibility(i6);
                            ViewPropertyAnimator animate = frameLayout.animate();
                            if (bb7Var.o) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            animate.alpha(f).start();
                            vb7Var2.a(bb7Var.q, true);
                            vb7Var.a(bb7Var.q, true);
                            qb7Var.I.a(!bb7Var.r, true);
                            qb7Var.i();
                        }
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(xa7 xa7Var, ra7 ra7Var, long j, pv1 pv1Var) {
        xa7 xa7Var2;
        pv1 pv1Var2;
        boolean z;
        za7 za7Var;
        int i;
        if (!this.i && xa7Var != null && (i = xa7Var.D) != 10 && i != 11 && i != 22 && i != 21 && i != 18 && i != 25 && i != 16) {
            xa7Var2 = xa7Var;
            pv1Var2 = pv1Var;
        } else {
            xa7Var2 = null;
            pv1Var2 = null;
        }
        if (xa7Var2 != null && (xa7Var2.f5() || xa7Var2.s4() || xa7Var2.D == 30)) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        if (xa7Var2 == null && pv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (ra7Var != null) {
            za7Var = new za7(this, null, 1, ra7Var.d, j, null);
            this.a = za7Var;
        } else {
            xa7 xa7Var3 = xa7Var2;
            if (xa7Var3 == null) {
                xa7Var3 = pv1Var2.a;
            }
            za7Var = new za7(this, null, 1, ss6.t(xa7Var3), j, null);
            this.a = za7Var;
        }
        if (!za7Var.e.isEmpty()) {
            this.d = pv1Var2;
            if (pv1Var2 != null) {
                this.e = pv1Var2.b;
                this.f = pv1Var2.c;
                return;
            }
            return;
        }
        this.a = null;
    }
}
