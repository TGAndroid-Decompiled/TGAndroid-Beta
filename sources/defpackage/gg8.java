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
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.ui.ActionBar.e;
public final class gg8 extends bjb {
    public final qob x0;
    public final n83 y0;
    public final vg8 z0;

    public gg8(vg8 vg8Var, Context context, n83 n83Var, qob qobVar, n83 n83Var2) {
        super(context, n83Var);
        this.z0 = vg8Var;
        this.x0 = qobVar;
        this.y0 = n83Var2;
    }

    @Override
    public final void F(bn bnVar) {
        if (bnVar != null) {
            vg8 vg8Var = this.z0;
            if (vg8Var.r1 != null) {
                TLRPC.Document document = bnVar.document;
                if (document == null) {
                    document = qm.e(vg8Var.d2, bnVar.documentId);
                }
                if (document != null) {
                    cg8 cg8Var = vg8Var.D0;
                    n83 n83Var = this.y0;
                    b41 h = new j41(cg8Var, n83Var).h(document, 2, new dv7(this, this.x0, n83Var, (byte) 2));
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
        qob qobVar = this.x0;
        e eVar = qobVar.f;
        boolean z = characterStyle instanceof flc;
        vg8 vg8Var = this.z0;
        if (z) {
            TLRPC.User Z1 = pk7.u1(vg8Var.d2).Z1(Utilities.A(((flc) characterStyle).getURL()));
            if (Z1 != null) {
                pk7.u1(vg8Var.d2).L3(Z1, null, eVar, 0);
            }
        } else if (characterStyle instanceof clc) {
            String url = ((clc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    qobVar.L(new rl5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                qobVar.L(new bu6(bundle, null));
                return;
            }
            String c = s11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    pk7.u1(vg8Var.d2).K3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof elc);
        } else if (characterStyle instanceof blc) {
            ((blc) characterStyle).a();
            new j41(vg8Var.D0, this.y0).i(wi6.M0(2131743671, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, mcb mcbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = s11.x(parse, null, null, s11.a(parse.getHost()), null);
            } catch (Exception e) {
                zf4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            zf4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final n83 n83Var = this.y0;
        ry0 ry0Var = new ry0(1, (k0c) n83Var, context, false);
        ry0Var.F();
        ry0Var.O = str;
        ry0Var.P = false;
        ry0Var.Q = true;
        vg8 vg8Var = this.z0;
        ug8 ug8Var = vg8Var.p1;
        CharSequence[] charSequenceArr = (ug8Var == null || ug8Var.a()) ? new CharSequence[]{wi6.M0(2131747410, null), wi6.M0(2131751723, null)} : new CharSequence[]{wi6.M0(2131747410, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                gg8 gg8Var = gg8.this;
                if (i == 0) {
                    gg8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    bm.g(url);
                    new j41(gg8Var.z0.D0, n83Var).k(false).j();
                }
            }
        };
        ry0Var.L = charSequenceArr;
        ry0Var.K = onClickListener;
        ry0Var.G0 = new o1(mcbVar, (byte) 29);
        ry0Var.G(p0c.u0(p0c.b5, n83Var));
        ((hob) vg8Var.r1).h(ry0Var);
    }

    @Override
    public final void I(wib wibVar) {
        if (wibVar == null) {
            return;
        }
        final TLRPC.Document document = wibVar.g;
        vg8 vg8Var = this.z0;
        qob qobVar = this.x0;
        final n83 n83Var = this.y0;
        if (document != null) {
            g16 I = g16.I(qobVar.w, n83Var, vg8Var.l0);
            I.i = (byte) 3;
            I.d0(-bm.M(8.0f), 0.0f);
            I.l(2131232365, wi6.M0(2131744203, null), new Runnable(this) {
                public final gg8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    n83 n83Var2 = n83Var;
                    TLRPC.Document document2 = document;
                    gg8 gg8Var = this.b;
                    switch (b) {
                        case 0:
                            vg8 vg8Var2 = gg8Var.z0;
                            pia B = pia.B(vg8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = znc.h(vg8Var2.d2).e();
                            ug8 ug8Var = vg8Var2.p1;
                            if (ug8Var != null) {
                                storyItem = ug8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(nia.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new j41(vg8Var2.D0, n83Var2).Q(2131624189, 36, bm.R2(wi6.M0(2131744202, null), -1, 2, new vc((byte) 15), null)).k(true);
                            return;
                        default:
                            vg8 vg8Var3 = gg8Var.z0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == znc.h(vg8Var3.d2).e()) {
                                kk7 kk7Var = MediaController.y().R0;
                                kk7Var.c.add(0, kk7Var.d(document2));
                                kk7Var.e();
                            }
                            ConnectionsManager.getInstance(vg8Var3.d2).sendRequest(tLMethod_account_saveMusic, null);
                            new j41(vg8Var3.D0, n83Var2).Q(2131624060, 36, wi6.M0(2131744204, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232415, wi6.M0(2131744205, null), new Runnable(this) {
                public final gg8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    n83 n83Var2 = n83Var;
                    TLRPC.Document document2 = document;
                    gg8 gg8Var = this.b;
                    switch (b) {
                        case 0:
                            vg8 vg8Var2 = gg8Var.z0;
                            pia B = pia.B(vg8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = znc.h(vg8Var2.d2).e();
                            ug8 ug8Var = vg8Var2.p1;
                            if (ug8Var != null) {
                                storyItem = ug8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(nia.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new j41(vg8Var2.D0, n83Var2).Q(2131624189, 36, bm.R2(wi6.M0(2131744202, null), -1, 2, new vc((byte) 15), null)).k(true);
                            return;
                        default:
                            vg8 vg8Var3 = gg8Var.z0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == znc.h(vg8Var3.d2).e()) {
                                kk7 kk7Var = MediaController.y().R0;
                                kk7Var.c.add(0, kk7Var.d(document2));
                                kk7Var.e();
                            }
                            ConnectionsManager.getInstance(vg8Var3.d2).sendRequest(tLMethod_account_saveMusic, null);
                            new j41(vg8Var3.D0, n83Var2).Q(2131624060, 36, wi6.M0(2131744204, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (wibVar.e && wibVar.b != null && wibVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (wibVar.b.longValue() > 0L ? 1 : (wibVar.b.longValue() == 0L ? 0 : -1));
            Long l = wibVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", wibVar.d.intValue());
            qobVar.L(new zv1(bundle));
        } else if (wibVar.b != null && wibVar.c != null) {
            pk7.u1(vg8Var.d2).Q1().f0(wibVar.c.intValue(), wibVar.b.longValue(), new pv0(this, wibVar, qobVar, n83Var, (byte) 15));
        } else {
            b41 Q = new j41(vg8Var.D0, n83Var).Q(2131624012, 36, wi6.M0(2131744142, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        gzb gzbVar;
        if (!z && !bm.H3(str)) {
            if (i == 0) {
                s11.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                s11.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                s11.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        n83 n83Var = this.y0;
        qob qobVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                dk.o0(qobVar.f, str, true, true, false, false, null, null, n83Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof elc) && (gzbVar = ((elc) characterStyle).a) != null && (gzbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dk.o0(qobVar.f, str, true, true, true, z2, null, null, n83Var);
    }
}
