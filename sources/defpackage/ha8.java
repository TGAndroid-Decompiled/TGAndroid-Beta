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
public final class ha8 extends icb {
    public final ohb x0;
    public final d73 y0;
    public final ya8 z0;

    public ha8(ya8 ya8Var, Context context, d73 d73Var, ohb ohbVar, d73 d73Var2) {
        super(context, d73Var);
        this.z0 = ya8Var;
        this.x0 = ohbVar;
        this.y0 = d73Var2;
    }

    @Override
    public final void F(gm gmVar) {
        if (gmVar != null) {
            ya8 ya8Var = this.z0;
            if (ya8Var.G1 != null) {
                TLRPC.Document document = gmVar.document;
                if (document == null) {
                    document = vl.e(ya8Var.s2, gmVar.documentId);
                }
                if (document != null) {
                    da8 da8Var = ya8Var.S0;
                    d73 d73Var = this.y0;
                    h31 h = new p31(da8Var, d73Var).h(document, 2, new mq7(this, this.x0, d73Var, (byte) 2));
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
        ohb ohbVar = this.x0;
        e eVar = ohbVar.f;
        boolean z = characterStyle instanceof odc;
        ya8 ya8Var = this.z0;
        if (z) {
            TLRPC.User X1 = fg7.s1(ya8Var.s2).X1(Utilities.A(((odc) characterStyle).getURL()));
            if (X1 != null) {
                fg7.s1(ya8Var.s2).I3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof ldc) {
            String url = ((ldc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    ohbVar.L(new th5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                ohbVar.L(new jp6(bundle, null));
                return;
            }
            String c = y01.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    fg7.s1(ya8Var.s2).H3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof ndc);
        } else if (characterStyle instanceof kdc) {
            ((kdc) characterStyle).a();
            new p31(ya8Var.S0, this.y0).i(ue6.M0(2131743837, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, pbb pbbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = y01.x(parse, null, null, y01.a(parse.getHost()), null);
            } catch (Exception e) {
                zd4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            zd4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final d73 d73Var = this.y0;
        yx0 yx0Var = new yx0(1, (atb) d73Var, context, false);
        yx0Var.G();
        yx0Var.O = str;
        yx0Var.P = false;
        yx0Var.Q = true;
        ya8 ya8Var = this.z0;
        xa8 xa8Var = ya8Var.E1;
        CharSequence[] charSequenceArr = (xa8Var == null || xa8Var.a()) ? new CharSequence[]{ue6.M0(2131747534, null), ue6.M0(2131751724, null)} : new CharSequence[]{ue6.M0(2131747534, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                ha8 ha8Var = ha8.this;
                if (i == 0) {
                    ha8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    gl.g(url);
                    new p31(ha8Var.z0.S0, d73Var).k(false).j();
                }
            }
        };
        yx0Var.L = charSequenceArr;
        yx0Var.K = onClickListener;
        yx0Var.G0 = new o1(pbbVar, (byte) 29);
        yx0Var.H(etb.v0(etb.h5, d73Var));
        ((fhb) ya8Var.G1).h(yx0Var);
    }

    @Override
    public final void I(dcb dcbVar) {
        if (dcbVar == null) {
            return;
        }
        final TLRPC.Document document = dcbVar.g;
        ya8 ya8Var = this.z0;
        ohb ohbVar = this.x0;
        final d73 d73Var = this.y0;
        if (document != null) {
            hx5 I = hx5.I(ohbVar.w, d73Var, ya8Var.A0);
            I.i = (byte) 3;
            I.d0(-gl.M(8.0f), 0.0f);
            I.l(2131232359, ue6.M0(2131744369, null), new Runnable(this) {
                public final ha8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    d73 d73Var2 = d73Var;
                    TLRPC.Document document2 = document;
                    ha8 ha8Var = this.b;
                    switch (b) {
                        case 0:
                            ya8 ya8Var2 = ha8Var.z0;
                            oca B = oca.B(ya8Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = dgc.h(ya8Var2.s2).e();
                            xa8 xa8Var = ya8Var2.E1;
                            if (xa8Var != null) {
                                storyItem = xa8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(mca.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new p31(ya8Var2.S0, d73Var2).Q(2131624187, 36, gl.O2(ue6.M0(2131744368, null), -1, 2, new jc((byte) 15), null)).k(true);
                            return;
                        default:
                            ya8 ya8Var3 = ha8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == dgc.h(ya8Var3.s2).e()) {
                                ag7 ag7Var = MediaController.z().R0;
                                ag7Var.c.add(0, ag7Var.d(document2));
                                ag7Var.e();
                            }
                            ConnectionsManager.getInstance(ya8Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new p31(ya8Var3.S0, d73Var2).Q(2131624058, 36, ue6.M0(2131744370, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232409, ue6.M0(2131744371, null), new Runnable(this) {
                public final ha8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    d73 d73Var2 = d73Var;
                    TLRPC.Document document2 = document;
                    ha8 ha8Var = this.b;
                    switch (b) {
                        case 0:
                            ya8 ya8Var2 = ha8Var.z0;
                            oca B = oca.B(ya8Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = dgc.h(ya8Var2.s2).e();
                            xa8 xa8Var = ya8Var2.E1;
                            if (xa8Var != null) {
                                storyItem = xa8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(mca.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new p31(ya8Var2.S0, d73Var2).Q(2131624187, 36, gl.O2(ue6.M0(2131744368, null), -1, 2, new jc((byte) 15), null)).k(true);
                            return;
                        default:
                            ya8 ya8Var3 = ha8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == dgc.h(ya8Var3.s2).e()) {
                                ag7 ag7Var = MediaController.z().R0;
                                ag7Var.c.add(0, ag7Var.d(document2));
                                ag7Var.e();
                            }
                            ConnectionsManager.getInstance(ya8Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new p31(ya8Var3.S0, d73Var2).Q(2131624058, 36, ue6.M0(2131744370, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (dcbVar.e && dcbVar.b != null && dcbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (dcbVar.b.longValue() > 0L ? 1 : (dcbVar.b.longValue() == 0L ? 0 : -1));
            Long l = dcbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", dcbVar.d.intValue());
            ohbVar.L(new ov1(bundle));
        } else if (dcbVar.b != null && dcbVar.c != null) {
            fg7.s1(ya8Var.s2).O1().f0(dcbVar.c.intValue(), dcbVar.b.longValue(), new wu0(this, dcbVar, ohbVar, d73Var, (byte) 14));
        } else {
            h31 Q = new p31(ya8Var.S0, d73Var).Q(2131624012, 36, ue6.M0(2131744308, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        wrb wrbVar;
        if (!z && !gl.E3(str)) {
            if (i == 0) {
                y01.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                y01.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                y01.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        d73 d73Var = this.y0;
        ohb ohbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                ij.o0(ohbVar.f, str, true, true, false, false, null, null, d73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof ndc) && (wrbVar = ((ndc) characterStyle).a) != null && (wrbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ij.o0(ohbVar.f, str, true, true, true, z2, null, null, d73Var);
    }
}
