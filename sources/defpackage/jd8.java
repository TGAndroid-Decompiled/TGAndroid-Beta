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
public final class jd8 extends pfb {
    public final ukb x0;
    public final e83 y0;
    public final zd8 z0;

    public jd8(zd8 zd8Var, Context context, e83 e83Var, ukb ukbVar, e83 e83Var2) {
        super(context, e83Var);
        this.z0 = zd8Var;
        this.x0 = ukbVar;
        this.y0 = e83Var2;
    }

    @Override
    public final void F(an anVar) {
        if (anVar != null) {
            zd8 zd8Var = this.z0;
            if (zd8Var.q1 != null) {
                TLRPC.Document document = anVar.document;
                if (document == null) {
                    document = pm.e(zd8Var.c2, anVar.documentId);
                }
                if (document != null) {
                    fd8 fd8Var = zd8Var.C0;
                    e83 e83Var = this.y0;
                    e41 h = new m41(fd8Var, e83Var).h(document, 2, new xs7(this, this.x0, e83Var, (byte) 2));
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
        ukb ukbVar = this.x0;
        e eVar = ukbVar.f;
        boolean z = characterStyle instanceof ngc;
        zd8 zd8Var = this.z0;
        if (z) {
            TLRPC.User X1 = li7.s1(zd8Var.c2).X1(Utilities.A(((ngc) characterStyle).getURL()));
            if (X1 != null) {
                li7.s1(zd8Var.c2).J3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof kgc) {
            String url = ((kgc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    ukbVar.L(new gk5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                ukbVar.L(new zr6(bundle, null));
                return;
            }
            String c = v11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    li7.s1(zd8Var.c2).I3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof mgc);
        } else if (characterStyle instanceof jgc) {
            ((jgc) characterStyle).a();
            new m41(zd8Var.C0, this.y0).i(jh6.M0(2131743766, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, lab labVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = v11.x(parse, null, null, v11.a(parse.getHost()), null);
            } catch (Exception e) {
                lf4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            lf4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final e83 e83Var = this.y0;
        vy0 vy0Var = new vy0(1, (ewb) e83Var, context, false);
        vy0Var.F();
        vy0Var.O = str;
        vy0Var.P = false;
        vy0Var.Q = true;
        zd8 zd8Var = this.z0;
        yd8 yd8Var = zd8Var.o1;
        CharSequence[] charSequenceArr = (yd8Var == null || yd8Var.a()) ? new CharSequence[]{jh6.M0(2131747475, null), jh6.M0(2131751726, null)} : new CharSequence[]{jh6.M0(2131747475, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                jd8 jd8Var = jd8.this;
                if (i == 0) {
                    jd8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    am.g(url);
                    new m41(jd8Var.z0.C0, e83Var).k(false).j();
                }
            }
        };
        vy0Var.L = charSequenceArr;
        vy0Var.K = onClickListener;
        vy0Var.G0 = new o1(labVar, (byte) 29);
        vy0Var.G(jwb.w0(jwb.h5, e83Var));
        ((lkb) zd8Var.q1).h(vy0Var);
    }

    @Override
    public final void I(kfb kfbVar) {
        if (kfbVar == null) {
            return;
        }
        final TLRPC.Document document = kfbVar.g;
        zd8 zd8Var = this.z0;
        ukb ukbVar = this.x0;
        final e83 e83Var = this.y0;
        if (document != null) {
            uz5 I = uz5.I(ukbVar.w, e83Var, zd8Var.k0);
            I.i = (byte) 3;
            I.d0(-am.M(8.0f), 0.0f);
            I.l(2131232361, jh6.M0(2131744298, null), new Runnable(this) {
                public final jd8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    e83 e83Var2 = e83Var;
                    TLRPC.Document document2 = document;
                    jd8 jd8Var = this.b;
                    switch (b) {
                        case 0:
                            zd8 zd8Var2 = jd8Var.z0;
                            ifa B = ifa.B(zd8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = djc.h(zd8Var2.c2).e();
                            yd8 yd8Var = zd8Var2.o1;
                            if (yd8Var != null) {
                                storyItem = yd8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(gfa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new m41(zd8Var2.C0, e83Var2).Q(2131624188, 36, am.Q2(jh6.M0(2131744297, null), -1, 2, new uc((byte) 15), null)).k(true);
                            return;
                        default:
                            zd8 zd8Var3 = jd8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == djc.h(zd8Var3.c2).e()) {
                                gi7 gi7Var = MediaController.y().R0;
                                gi7Var.c.add(0, gi7Var.d(document2));
                                gi7Var.e();
                            }
                            ConnectionsManager.getInstance(zd8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new m41(zd8Var3.C0, e83Var2).Q(2131624059, 36, jh6.M0(2131744299, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232411, jh6.M0(2131744300, null), new Runnable(this) {
                public final jd8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    e83 e83Var2 = e83Var;
                    TLRPC.Document document2 = document;
                    jd8 jd8Var = this.b;
                    switch (b) {
                        case 0:
                            zd8 zd8Var2 = jd8Var.z0;
                            ifa B = ifa.B(zd8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = djc.h(zd8Var2.c2).e();
                            yd8 yd8Var = zd8Var2.o1;
                            if (yd8Var != null) {
                                storyItem = yd8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(gfa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new m41(zd8Var2.C0, e83Var2).Q(2131624188, 36, am.Q2(jh6.M0(2131744297, null), -1, 2, new uc((byte) 15), null)).k(true);
                            return;
                        default:
                            zd8 zd8Var3 = jd8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == djc.h(zd8Var3.c2).e()) {
                                gi7 gi7Var = MediaController.y().R0;
                                gi7Var.c.add(0, gi7Var.d(document2));
                                gi7Var.e();
                            }
                            ConnectionsManager.getInstance(zd8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new m41(zd8Var3.C0, e83Var2).Q(2131624059, 36, jh6.M0(2131744299, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (kfbVar.e && kfbVar.b != null && kfbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (kfbVar.b.longValue() > 0L ? 1 : (kfbVar.b.longValue() == 0L ? 0 : -1));
            Long l = kfbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", kfbVar.d.intValue());
            ukbVar.L(new hw1(bundle));
        } else if (kfbVar.b != null && kfbVar.c != null) {
            li7.s1(zd8Var.c2).O1().f0(kfbVar.c.intValue(), kfbVar.b.longValue(), new tv0(this, kfbVar, ukbVar, e83Var, (byte) 15));
        } else {
            e41 Q = new m41(zd8Var.C0, e83Var).Q(2131624012, 36, jh6.M0(2131744237, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        bvb bvbVar;
        if (!z && !am.G3(str)) {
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
        e83 e83Var = this.y0;
        ukb ukbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                ck.o0(ukbVar.f, str, true, true, false, false, null, null, e83Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof mgc) && (bvbVar = ((mgc) characterStyle).a) != null && (bvbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ck.o0(ukbVar.f, str, true, true, true, z2, null, null, e83Var);
    }
}
