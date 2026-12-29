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
public final class eg8 extends zgb {
    public final lmb A0;
    public final y73 B0;
    public final tg8 C0;

    public eg8(tg8 tg8Var, Context context, y73 y73Var, lmb lmbVar, y73 y73Var2) {
        super(context, y73Var);
        this.C0 = tg8Var;
        this.A0 = lmbVar;
        this.B0 = y73Var2;
    }

    @Override
    public final void F(nn nnVar) {
        if (nnVar != null) {
            tg8 tg8Var = this.C0;
            if (tg8Var.u1 != null) {
                TLRPC.Document document = nnVar.document;
                if (document == null) {
                    document = cn.e(tg8Var.g2, nnVar.documentId);
                }
                if (document != null) {
                    ag8 ag8Var = tg8Var.G0;
                    y73 y73Var = this.B0;
                    o41 h = new v41(ag8Var, y73Var).h(document, 2, new wy6(this, this.A0, y73Var, (byte) 5));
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
        lmb lmbVar = this.A0;
        e eVar = lmbVar.f;
        boolean z = characterStyle instanceof c7f;
        tg8 tg8Var = this.C0;
        if (z) {
            k2d b2 = mk7.w1(tg8Var.g2).b2(Utilities.B(((c7f) characterStyle).getURL()));
            if (b2 != null) {
                mk7.w1(tg8Var.g2).N3(b2, null, eVar, 0);
            }
        } else if (characterStyle instanceof z6f) {
            String url = ((z6f) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    lmbVar.L(new kl5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                lmbVar.L(new gu6(bundle, null));
                return;
            }
            String c = f21.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    mk7.w1(tg8Var.g2).M3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof b7f);
        } else if (characterStyle instanceof y6f) {
            ((y6f) characterStyle).a();
            new v41(tg8Var.G0, this.B0).i(fj6.M0(2131743609, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, qwa qwaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = f21.x(parse, null, null, f21.a(parse.getHost()), null);
            } catch (Exception e) {
                ug4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ug4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final y73 y73Var = this.B0;
        dz0 dz0Var = new dz0(1, (ule) y73Var, context, false);
        dz0Var.D();
        dz0Var.R = str;
        dz0Var.S = false;
        dz0Var.T = true;
        tg8 tg8Var = this.C0;
        sg8 sg8Var = tg8Var.s1;
        CharSequence[] charSequenceArr = (sg8Var == null || sg8Var.a()) ? new CharSequence[]{fj6.M0(2131747349, null), fj6.M0(2131751690, null)} : new CharSequence[]{fj6.M0(2131747349, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                eg8 eg8Var = eg8.this;
                if (i == 0) {
                    eg8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    nm.g(url);
                    new v41(eg8Var.C0.G0, y73Var).k(false).j();
                }
            }
        };
        dz0Var.O = charSequenceArr;
        dz0Var.N = onClickListener;
        dz0Var.J0 = new n1(qwaVar, (byte) 29);
        dz0Var.E(yle.u0(yle.b5, y73Var));
        ((cmb) tg8Var.u1).h(dz0Var);
    }

    @Override
    public final void I(ugb ugbVar) {
        if (ugbVar == null) {
            return;
        }
        final TLRPC.Document document = ugbVar.g;
        tg8 tg8Var = this.C0;
        lmb lmbVar = this.A0;
        final y73 y73Var = this.B0;
        if (document != null) {
            h16 I = h16.I(lmbVar.w, y73Var, tg8Var.o0);
            I.i = (byte) 3;
            I.d0(-nm.M(8.0f), 0.0f);
            I.l(2131232366, fj6.M0(2131744142, null), new Runnable(this) {
                public final eg8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    y73 y73Var2 = y73Var;
                    TLRPC.Document document2 = document;
                    eg8 eg8Var = this.b;
                    switch (b) {
                        case 0:
                            tg8 tg8Var2 = eg8Var.C0;
                            oha B = oha.B(tg8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = t9f.h(tg8Var2.g2).e();
                            sg8 sg8Var = tg8Var2.s1;
                            if (sg8Var != null) {
                                storyItem = sg8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(mha.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new v41(tg8Var2.G0, y73Var2).Q(2131624202, 36, nm.S2(fj6.M0(2131744141, null), -1, 2, new sd((byte) 15), null)).k(true);
                            return;
                        default:
                            tg8 tg8Var3 = eg8Var.C0;
                            ?? tLMethod = new TLMethod();
                            z5c z5cVar = new z5c((byte) 0);
                            tLMethod.id = z5cVar;
                            z5cVar.id = document2.id;
                            z5cVar.access_hash = document2.access_hash;
                            z5cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == t9f.h(tg8Var3.g2).e()) {
                                hk7 hk7Var = MediaController.x().U0;
                                hk7Var.c.add(0, hk7Var.d(document2));
                                hk7Var.e();
                            }
                            ConnectionsManager.getInstance(tg8Var3.g2).sendRequest(tLMethod, null);
                            new v41(tg8Var3.G0, y73Var2).Q(2131624074, 36, fj6.M0(2131744143, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232416, fj6.M0(2131744144, null), new Runnable(this) {
                public final eg8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    y73 y73Var2 = y73Var;
                    TLRPC.Document document2 = document;
                    eg8 eg8Var = this.b;
                    switch (b) {
                        case 0:
                            tg8 tg8Var2 = eg8Var.C0;
                            oha B = oha.B(tg8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = t9f.h(tg8Var2.g2).e();
                            sg8 sg8Var = tg8Var2.s1;
                            if (sg8Var != null) {
                                storyItem = sg8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(mha.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new v41(tg8Var2.G0, y73Var2).Q(2131624202, 36, nm.S2(fj6.M0(2131744141, null), -1, 2, new sd((byte) 15), null)).k(true);
                            return;
                        default:
                            tg8 tg8Var3 = eg8Var.C0;
                            ?? tLMethod = new TLMethod();
                            z5c z5cVar = new z5c((byte) 0);
                            tLMethod.id = z5cVar;
                            z5cVar.id = document2.id;
                            z5cVar.access_hash = document2.access_hash;
                            z5cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == t9f.h(tg8Var3.g2).e()) {
                                hk7 hk7Var = MediaController.x().U0;
                                hk7Var.c.add(0, hk7Var.d(document2));
                                hk7Var.e();
                            }
                            ConnectionsManager.getInstance(tg8Var3.g2).sendRequest(tLMethod, null);
                            new v41(tg8Var3.G0, y73Var2).Q(2131624074, 36, fj6.M0(2131744143, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (ugbVar.e && ugbVar.b != null && ugbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (ugbVar.b.longValue() > 0L ? 1 : (ugbVar.b.longValue() == 0L ? 0 : -1));
            Long l = ugbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", ugbVar.d.intValue());
            lmbVar.L(new yv1(bundle));
        } else if (ugbVar.b != null && ugbVar.c != null) {
            mk7.w1(tg8Var.g2).S1().f0(ugbVar.c.intValue(), ugbVar.b.longValue(), new bw0(this, ugbVar, lmbVar, y73Var, (byte) 15));
        } else {
            o41 Q = new v41(tg8Var.G0, y73Var).Q(2131624012, 36, fj6.M0(2131744080, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        oke okeVar;
        if (!z && !nm.I3(str)) {
            if (i == 0) {
                f21.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                f21.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                f21.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        y73 y73Var = this.B0;
        lmb lmbVar = this.A0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                qk.o0(lmbVar.f, str, true, true, false, false, null, null, y73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof b7f) && (okeVar = ((b7f) characterStyle).a) != null && (okeVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qk.o0(lmbVar.f, str, true, true, true, z2, null, null, y73Var);
    }
}
