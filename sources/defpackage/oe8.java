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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class oe8 extends ehb {
    public final nmb x0;
    public final s83 y0;
    public final ef8 z0;

    public oe8(ef8 ef8Var, Context context, s83 s83Var, nmb nmbVar, s83 s83Var2) {
        super(context, s83Var);
        this.z0 = ef8Var;
        this.x0 = nmbVar;
        this.y0 = s83Var2;
    }

    @Override
    public final void F(bn bnVar) {
        if (bnVar != null) {
            ef8 ef8Var = this.z0;
            if (ef8Var.r1 != null) {
                TLRPC.Document document = bnVar.document;
                if (document == null) {
                    document = qm.e(ef8Var.d2, bnVar.documentId);
                }
                if (document != null) {
                    ke8 ke8Var = ef8Var.D0;
                    s83 s83Var = this.y0;
                    e41 h = new m41(ke8Var, s83Var).h(document, 2, new xt7(this, this.x0, s83Var, (byte) 2));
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
        nmb nmbVar = this.x0;
        e eVar = nmbVar.f;
        boolean z = characterStyle instanceof nic;
        ef8 ef8Var = this.z0;
        if (z) {
            TLRPC.User X1 = lj7.s1(ef8Var.d2).X1(Utilities.A(((nic) characterStyle).getURL()));
            if (X1 != null) {
                lj7.s1(ef8Var.d2).J3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof kic) {
            String url = ((kic) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    nmbVar.L(new dl5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                nmbVar.L(new ws6(bundle, null));
                return;
            }
            String c = v11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    lj7.s1(ef8Var.d2).I3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof mic);
        } else if (characterStyle instanceof jic) {
            ((jic) characterStyle).a();
            new m41(ef8Var.D0, this.y0).i(hi6.M0(2131743750, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, x8b x8bVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = v11.x(parse, null, null, v11.a(parse.getHost()), null);
            } catch (Exception e) {
                bg4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            bg4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final s83 s83Var = this.y0;
        vy0 vy0Var = new vy0(1, (yxb) s83Var, context, false);
        vy0Var.G();
        vy0Var.O = str;
        vy0Var.P = false;
        vy0Var.Q = true;
        ef8 ef8Var = this.z0;
        df8 df8Var = ef8Var.p1;
        CharSequence[] charSequenceArr = (df8Var == null || df8Var.a()) ? new CharSequence[]{hi6.M0(2131747459, null), hi6.M0(2131751726, null)} : new CharSequence[]{hi6.M0(2131747459, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                oe8 oe8Var = oe8.this;
                if (i == 0) {
                    oe8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    bm.g(url);
                    new m41(oe8Var.z0.D0, s83Var).k(false).j();
                }
            }
        };
        vy0Var.L = charSequenceArr;
        vy0Var.K = onClickListener;
        vy0Var.G0 = new o1(x8bVar, (byte) 29);
        vy0Var.H(cyb.u0(cyb.b5, s83Var));
        ((emb) ef8Var.r1).h(vy0Var);
    }

    @Override
    public final void I(zgb zgbVar) {
        if (zgbVar == null) {
            return;
        }
        final TLRPC.Document document = zgbVar.g;
        ef8 ef8Var = this.z0;
        nmb nmbVar = this.x0;
        final s83 s83Var = this.y0;
        if (document != null) {
            s06 I = s06.I(nmbVar.w, s83Var, ef8Var.l0);
            I.i = (byte) 3;
            I.d0(-bm.M(8.0f), 0.0f);
            I.l(2131232361, hi6.M0(2131744282, null), new Runnable(this) {
                public final oe8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    s83 s83Var2 = s83Var;
                    TLRPC.Document document2 = document;
                    oe8 oe8Var = this.b;
                    switch (b) {
                        case 0:
                            ef8 ef8Var2 = oe8Var.z0;
                            qga B = qga.B(ef8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = dlc.h(ef8Var2.d2).e();
                            df8 df8Var = ef8Var2.p1;
                            if (df8Var != null) {
                                storyItem = df8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(oga.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new m41(ef8Var2.D0, s83Var2).Q(2131624188, 36, bm.Q2(hi6.M0(2131744281, null), -1, 2, new vc((byte) 15), null)).k(true);
                            return;
                        default:
                            ef8 ef8Var3 = oe8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == dlc.h(ef8Var3.d2).e()) {
                                gj7 gj7Var = MediaController.y().R0;
                                gj7Var.c.add(0, gj7Var.d(document2));
                                gj7Var.e();
                            }
                            ConnectionsManager.getInstance(ef8Var3.d2).sendRequest(tL_account_saveMusic, null);
                            new m41(ef8Var3.D0, s83Var2).Q(2131624059, 36, hi6.M0(2131744283, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232411, hi6.M0(2131744284, null), new Runnable(this) {
                public final oe8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    s83 s83Var2 = s83Var;
                    TLRPC.Document document2 = document;
                    oe8 oe8Var = this.b;
                    switch (b) {
                        case 0:
                            ef8 ef8Var2 = oe8Var.z0;
                            qga B = qga.B(ef8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = dlc.h(ef8Var2.d2).e();
                            df8 df8Var = ef8Var2.p1;
                            if (df8Var != null) {
                                storyItem = df8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(oga.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new m41(ef8Var2.D0, s83Var2).Q(2131624188, 36, bm.Q2(hi6.M0(2131744281, null), -1, 2, new vc((byte) 15), null)).k(true);
                            return;
                        default:
                            ef8 ef8Var3 = oe8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == dlc.h(ef8Var3.d2).e()) {
                                gj7 gj7Var = MediaController.y().R0;
                                gj7Var.c.add(0, gj7Var.d(document2));
                                gj7Var.e();
                            }
                            ConnectionsManager.getInstance(ef8Var3.d2).sendRequest(tL_account_saveMusic, null);
                            new m41(ef8Var3.D0, s83Var2).Q(2131624059, 36, hi6.M0(2131744283, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (zgbVar.e && zgbVar.b != null && zgbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (zgbVar.b.longValue() > 0L ? 1 : (zgbVar.b.longValue() == 0L ? 0 : -1));
            Long l = zgbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", zgbVar.d.intValue());
            nmbVar.L(new gw1(bundle));
        } else if (zgbVar.b != null && zgbVar.c != null) {
            lj7.s1(ef8Var.d2).O1().f0(zgbVar.c.intValue(), zgbVar.b.longValue(), new tv0(this, zgbVar, nmbVar, s83Var, (byte) 15));
        } else {
            e41 Q = new m41(ef8Var.D0, s83Var).Q(2131624012, 36, hi6.M0(2131744221, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        vwb vwbVar;
        if (!z && !bm.G3(str)) {
            if (i == 0) {
                v11.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                v11.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                v11.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        s83 s83Var = this.y0;
        nmb nmbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                dk.o0(nmbVar.f, str, true, true, false, false, null, null, s83Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof mic) && (vwbVar = ((mic) characterStyle).a) != null && (vwbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dk.o0(nmbVar.f, str, true, true, true, z2, null, null, s83Var);
    }
}
