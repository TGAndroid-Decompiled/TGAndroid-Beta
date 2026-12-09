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
public final class sd8 extends ufb {
    public final zkb x0;
    public final g83 y0;
    public final ie8 z0;

    public sd8(ie8 ie8Var, Context context, g83 g83Var, zkb zkbVar, g83 g83Var2) {
        super(context, g83Var);
        this.z0 = ie8Var;
        this.x0 = zkbVar;
        this.y0 = g83Var2;
    }

    @Override
    public final void F(bn bnVar) {
        if (bnVar != null) {
            ie8 ie8Var = this.z0;
            if (ie8Var.q1 != null) {
                TLRPC.Document document = bnVar.document;
                if (document == null) {
                    document = qm.e(ie8Var.c2, bnVar.documentId);
                }
                if (document != null) {
                    od8 od8Var = ie8Var.C0;
                    g83 g83Var = this.y0;
                    e41 h = new m41(od8Var, g83Var).h(document, 2, new cg7(this, this.x0, g83Var, (byte) 3));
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
        zkb zkbVar = this.x0;
        e eVar = zkbVar.f;
        boolean z = characterStyle instanceof zgc;
        ie8 ie8Var = this.z0;
        if (z) {
            TLRPC.User X1 = xi7.s1(ie8Var.c2).X1(Utilities.A(((zgc) characterStyle).getURL()));
            if (X1 != null) {
                xi7.s1(ie8Var.c2).J3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof wgc) {
            String url = ((wgc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    zkbVar.L(new hk5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                zkbVar.L(new as6(bundle, null));
                return;
            }
            String c = v11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    xi7.s1(ie8Var.c2).I3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof ygc);
        } else if (characterStyle instanceof vgc) {
            ((vgc) characterStyle).a();
            new m41(ie8Var.C0, this.y0).i(kh6.M0(2131743780, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, n7b n7bVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = v11.x(parse, null, null, v11.a(parse.getHost()), null);
            } catch (Exception e) {
                mf4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            mf4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final g83 g83Var = this.y0;
        vy0 vy0Var = new vy0(1, (iwb) g83Var, context, false);
        vy0Var.G();
        vy0Var.O = str;
        vy0Var.P = false;
        vy0Var.Q = true;
        ie8 ie8Var = this.z0;
        he8 he8Var = ie8Var.o1;
        CharSequence[] charSequenceArr = (he8Var == null || he8Var.a()) ? new CharSequence[]{kh6.M0(2131747483, null), kh6.M0(2131751725, null)} : new CharSequence[]{kh6.M0(2131747483, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                sd8 sd8Var = sd8.this;
                if (i == 0) {
                    sd8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    bm.g(url);
                    new m41(sd8Var.z0.C0, g83Var).k(false).j();
                }
            }
        };
        vy0Var.L = charSequenceArr;
        vy0Var.K = onClickListener;
        vy0Var.G0 = new o1(n7bVar, (byte) 29);
        vy0Var.H(nwb.w0(nwb.h5, g83Var));
        ((qkb) ie8Var.q1).h(vy0Var);
    }

    @Override
    public final void I(pfb pfbVar) {
        if (pfbVar == null) {
            return;
        }
        final TLRPC.Document document = pfbVar.g;
        ie8 ie8Var = this.z0;
        zkb zkbVar = this.x0;
        final g83 g83Var = this.y0;
        if (document != null) {
            wz5 I = wz5.I(zkbVar.w, g83Var, ie8Var.k0);
            I.i = (byte) 3;
            I.d0(-bm.M(8.0f), 0.0f);
            I.l(2131232361, kh6.M0(2131744312, null), new Runnable(this) {
                public final sd8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    g83 g83Var2 = g83Var;
                    TLRPC.Document document2 = document;
                    sd8 sd8Var = this.b;
                    switch (b) {
                        case 0:
                            ie8 ie8Var2 = sd8Var.z0;
                            qfa B = qfa.B(ie8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = njc.h(ie8Var2.c2).e();
                            he8 he8Var = ie8Var2.o1;
                            if (he8Var != null) {
                                storyItem = he8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(ofa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new m41(ie8Var2.C0, g83Var2).Q(2131624188, 36, bm.Q2(kh6.M0(2131744311, null), -1, 2, new vc((byte) 15), null)).k(true);
                            return;
                        default:
                            ie8 ie8Var3 = sd8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == njc.h(ie8Var3.c2).e()) {
                                si7 si7Var = MediaController.z().R0;
                                si7Var.c.add(0, si7Var.d(document2));
                                si7Var.e();
                            }
                            ConnectionsManager.getInstance(ie8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new m41(ie8Var3.C0, g83Var2).Q(2131624059, 36, kh6.M0(2131744313, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232411, kh6.M0(2131744314, null), new Runnable(this) {
                public final sd8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    g83 g83Var2 = g83Var;
                    TLRPC.Document document2 = document;
                    sd8 sd8Var = this.b;
                    switch (b) {
                        case 0:
                            ie8 ie8Var2 = sd8Var.z0;
                            qfa B = qfa.B(ie8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = njc.h(ie8Var2.c2).e();
                            he8 he8Var = ie8Var2.o1;
                            if (he8Var != null) {
                                storyItem = he8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(ofa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new m41(ie8Var2.C0, g83Var2).Q(2131624188, 36, bm.Q2(kh6.M0(2131744311, null), -1, 2, new vc((byte) 15), null)).k(true);
                            return;
                        default:
                            ie8 ie8Var3 = sd8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == njc.h(ie8Var3.c2).e()) {
                                si7 si7Var = MediaController.z().R0;
                                si7Var.c.add(0, si7Var.d(document2));
                                si7Var.e();
                            }
                            ConnectionsManager.getInstance(ie8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new m41(ie8Var3.C0, g83Var2).Q(2131624059, 36, kh6.M0(2131744313, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (pfbVar.e && pfbVar.b != null && pfbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (pfbVar.b.longValue() > 0L ? 1 : (pfbVar.b.longValue() == 0L ? 0 : -1));
            Long l = pfbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", pfbVar.d.intValue());
            zkbVar.L(new kw1(bundle));
        } else if (pfbVar.b != null && pfbVar.c != null) {
            xi7.s1(ie8Var.c2).O1().f0(pfbVar.c.intValue(), pfbVar.b.longValue(), new tv0(this, pfbVar, zkbVar, g83Var, (byte) 15));
        } else {
            e41 Q = new m41(ie8Var.C0, g83Var).Q(2131624012, 36, kh6.M0(2131744251, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        fvb fvbVar;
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
        g83 g83Var = this.y0;
        zkb zkbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                dk.o0(zkbVar.f, str, true, true, false, false, null, null, g83Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof ygc) && (fvbVar = ((ygc) characterStyle).a) != null && (fvbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dk.o0(zkbVar.f, str, true, true, true, z2, null, null, g83Var);
    }
}
