package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import java.net.URLDecoder;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class me8 extends gfb {
    public final qkb A0;
    public final x73 B0;
    public final bf8 C0;

    public me8(bf8 bf8Var, Context context, x73 x73Var, qkb qkbVar, x73 x73Var2) {
        super(context, x73Var);
        this.C0 = bf8Var;
        this.A0 = qkbVar;
        this.B0 = x73Var2;
    }

    @Override
    public final void F(nn nnVar) {
        if (nnVar != null) {
            bf8 bf8Var = this.C0;
            if (bf8Var.u1 != null) {
                TLRPC.Document document = nnVar.document;
                if (document == null) {
                    document = cn.e(bf8Var.g2, nnVar.documentId);
                }
                if (document != null) {
                    ie8 ie8Var = bf8Var.G0;
                    x73 x73Var = this.B0;
                    n41 h = new u41(ie8Var, x73Var).h(document, 2, new bg7(this, this.A0, x73Var, (byte) 3));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override
    public final void G(CharacterStyle characterStyle, View view) {
        qkb qkbVar = this.A0;
        e eVar = qkbVar.f;
        boolean z = characterStyle instanceof k3f;
        bf8 bf8Var = this.C0;
        if (z) {
            qzc b2 = gj7.w1(bf8Var.g2).b2(Utilities.B(((k3f) characterStyle).getURL()));
            if (b2 != null) {
                gj7.w1(bf8Var.g2).P3(b2, null, eVar, 0);
            }
        } else if (characterStyle instanceof h3f) {
            String url = ((h3f) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    qkbVar.L(new il5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                qkbVar.L(new zs6(bundle, null));
                return;
            }
            String c = e21.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    gj7.w1(bf8Var.g2).O3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof j3f);
        } else if (characterStyle instanceof g3f) {
            ((g3f) characterStyle).a();
            new u41(bf8Var.G0, this.B0).i(ki6.M0(2131743643, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, zya zyaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = e21.x(parse, null, null, e21.a(parse.getHost()), null);
            } catch (Exception e) {
                tg4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            tg4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final x73 x73Var = this.B0;
        dz0 dz0Var = new dz0(1, (wie) x73Var, context, false);
        dz0Var.D();
        dz0Var.R = str;
        dz0Var.S = false;
        dz0Var.T = true;
        bf8 bf8Var = this.C0;
        af8 af8Var = bf8Var.s1;
        CharSequence[] charSequenceArr = (af8Var == null || af8Var.a()) ? new CharSequence[]{ki6.M0(2131747382, null), ki6.M0(2131751690, null)} : new CharSequence[]{ki6.M0(2131747382, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                me8 me8Var = me8.this;
                if (i == 0) {
                    me8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    nm.g(url);
                    new u41(me8Var.C0.G0, x73Var).k(false).j();
                }
            }
        };
        dz0Var.O = charSequenceArr;
        dz0Var.N = onClickListener;
        dz0Var.J0 = new n1(zyaVar, (byte) 29);
        dz0Var.E(aje.u0(aje.b5, x73Var));
        ((hkb) bf8Var.u1).h(dz0Var);
    }

    @Override
    public final void I(bfb bfbVar) {
        if (bfbVar == null) {
            return;
        }
        final TLRPC.Document document = bfbVar.g;
        bf8 bf8Var = this.C0;
        qkb qkbVar = this.A0;
        final x73 x73Var = this.B0;
        if (document != null) {
            g16 I = g16.I(qkbVar.w, x73Var, bf8Var.o0);
            I.i = (byte) 3;
            I.d0(-nm.M(8.0f), 0.0f);
            I.l(2131232366, ki6.M0(2131744175, null), new Runnable(this) {
                public final me8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    x73 x73Var2 = x73Var;
                    TLRPC.Document document2 = document;
                    me8 me8Var = this.b;
                    switch (b) {
                        case 0:
                            bf8 bf8Var2 = me8Var.C0;
                            vfa B = vfa.B(bf8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = b6f.h(bf8Var2.g2).e();
                            af8 af8Var = bf8Var2.s1;
                            if (af8Var != null) {
                                storyItem = af8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(tfa.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new u41(bf8Var2.G0, x73Var2).Q(2131624202, 36, nm.S2(ki6.M0(2131744174, null), -1, 2, new sd((byte) 15), null)).k(true);
                            return;
                        default:
                            bf8 bf8Var3 = me8Var.C0;
                            ?? tLMethod = new TLMethod();
                            i3c i3cVar = new i3c((byte) 0);
                            tLMethod.id = i3cVar;
                            i3cVar.id = document2.id;
                            i3cVar.access_hash = document2.access_hash;
                            i3cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == b6f.h(bf8Var3.g2).e()) {
                                bj7 bj7Var = MediaController.x().U0;
                                bj7Var.c.add(0, bj7Var.d(document2));
                                bj7Var.e();
                            }
                            ConnectionsManager.getInstance(bf8Var3.g2).sendRequest(tLMethod, null);
                            new u41(bf8Var3.G0, x73Var2).Q(2131624074, 36, ki6.M0(2131744176, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232416, ki6.M0(2131744177, null), new Runnable(this) {
                public final me8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    x73 x73Var2 = x73Var;
                    TLRPC.Document document2 = document;
                    me8 me8Var = this.b;
                    switch (b) {
                        case 0:
                            bf8 bf8Var2 = me8Var.C0;
                            vfa B = vfa.B(bf8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = b6f.h(bf8Var2.g2).e();
                            af8 af8Var = bf8Var2.s1;
                            if (af8Var != null) {
                                storyItem = af8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(tfa.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new u41(bf8Var2.G0, x73Var2).Q(2131624202, 36, nm.S2(ki6.M0(2131744174, null), -1, 2, new sd((byte) 15), null)).k(true);
                            return;
                        default:
                            bf8 bf8Var3 = me8Var.C0;
                            ?? tLMethod = new TLMethod();
                            i3c i3cVar = new i3c((byte) 0);
                            tLMethod.id = i3cVar;
                            i3cVar.id = document2.id;
                            i3cVar.access_hash = document2.access_hash;
                            i3cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == b6f.h(bf8Var3.g2).e()) {
                                bj7 bj7Var = MediaController.x().U0;
                                bj7Var.c.add(0, bj7Var.d(document2));
                                bj7Var.e();
                            }
                            ConnectionsManager.getInstance(bf8Var3.g2).sendRequest(tLMethod, null);
                            new u41(bf8Var3.G0, x73Var2).Q(2131624074, 36, ki6.M0(2131744176, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (bfbVar.e && bfbVar.b != null && bfbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (bfbVar.b.longValue() > 0L ? 1 : (bfbVar.b.longValue() == 0L ? 0 : -1));
            Long l = bfbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", bfbVar.d.intValue());
            qkbVar.L(new yv1(bundle));
        } else if (bfbVar.b != null && bfbVar.c != null) {
            gj7.w1(bf8Var.g2).S1().f0(bfbVar.c.intValue(), bfbVar.b.longValue(), new bw0(this, bfbVar, qkbVar, x73Var, (byte) 15));
        } else {
            n41 Q = new u41(bf8Var.G0, x73Var).Q(2131624012, 36, ki6.M0(2131744114, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        she sheVar;
        if (!z && !nm.I3(str)) {
            if (i == 0) {
                e21.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                e21.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                e21.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        x73 x73Var = this.B0;
        qkb qkbVar = this.A0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                qk.o0(qkbVar.f, str, true, true, false, false, null, null, x73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof j3f) && (sheVar = ((j3f) characterStyle).a) != null && (sheVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qk.o0(qkbVar.f, str, true, true, true, z2, null, null, x73Var);
    }
}
