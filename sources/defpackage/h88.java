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
public final class h88 extends eab {
    public final lfb x0;
    public final f73 y0;
    public final x88 z0;

    public h88(x88 x88Var, Context context, f73 f73Var, lfb lfbVar, f73 f73Var2) {
        super(context, f73Var);
        this.z0 = x88Var;
        this.x0 = lfbVar;
        this.y0 = f73Var2;
    }

    @Override
    public final void F(hn hnVar) {
        if (hnVar != null) {
            x88 x88Var = this.z0;
            if (x88Var.G1 != null) {
                TLRPC.Document document = hnVar.document;
                if (document == null) {
                    document = wm.e(x88Var.s2, hnVar.documentId);
                }
                if (document != null) {
                    c88 c88Var = x88Var.S0;
                    f73 f73Var = this.y0;
                    v31 h = new d41(c88Var, f73Var).h(document, 2, new e88(this, this.x0, f73Var, (byte) 0));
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
        lfb lfbVar = this.x0;
        e eVar = lfbVar.f;
        boolean z = characterStyle instanceof lbc;
        x88 x88Var = this.z0;
        if (z) {
            TLRPC.User Y1 = ye7.t1(x88Var.s2).Y1(Utilities.A(((lbc) characterStyle).getURL()));
            if (Y1 != null) {
                ye7.t1(x88Var.s2).J3(Y1, null, eVar, 0);
            }
        } else if (characterStyle instanceof ibc) {
            String url = ((ibc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    lfbVar.L(new ng5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                lfbVar.L(new co6(bundle, null));
                return;
            }
            String c = m11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    ye7.t1(x88Var.s2).I3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof kbc);
        } else if (characterStyle instanceof hbc) {
            hbc hbcVar = (hbc) characterStyle;
            hm.g(hbcVar.a.subSequence(hbcVar.b, hbcVar.c).toString());
            new d41(x88Var.S0, this.y0).i(nd6.M0(2131743815, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, bab babVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = m11.x(parse, null, null, m11.a(parse.getHost()), null);
            } catch (Exception e) {
                fd4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            fd4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final f73 f73Var = this.y0;
        my0 my0Var = new my0(1, (wqb) f73Var, context, false);
        my0Var.J();
        my0Var.P = str;
        my0Var.Q = false;
        my0Var.R = true;
        x88 x88Var = this.z0;
        w88 w88Var = x88Var.E1;
        CharSequence[] charSequenceArr = (w88Var == null || w88Var.a()) ? new CharSequence[]{nd6.M0(2131747512, null), nd6.M0(2131751700, null)} : new CharSequence[]{nd6.M0(2131747512, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                h88 h88Var = h88.this;
                if (i == 0) {
                    h88Var.G(uRLSpan, view);
                } else if (i == 1) {
                    hm.g(url);
                    new d41(h88Var.z0.S0, f73Var).k(false).j();
                }
            }
        };
        my0Var.M = charSequenceArr;
        my0Var.L = onClickListener;
        my0Var.I0 = new o1(babVar, (byte) 28);
        my0Var.K(brb.v0(brb.h5, f73Var));
        ((cfb) x88Var.G1).h(my0Var);
    }

    @Override
    public final void I(y9b y9bVar) {
        if (y9bVar == null) {
            return;
        }
        final TLRPC.Document document = y9bVar.g;
        x88 x88Var = this.z0;
        lfb lfbVar = this.x0;
        final f73 f73Var = this.y0;
        if (document != null) {
            bw5 G = bw5.G(lfbVar.w, f73Var, x88Var.A0);
            G.i = (byte) 3;
            G.b0(-hm.L(8.0f), 0.0f);
            G.k(2131232357, nd6.M0(2131744347, null), new Runnable(this) {
                public final h88 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    f73 f73Var2 = f73Var;
                    TLRPC.Document document2 = document;
                    h88 h88Var = this.b;
                    switch (b) {
                        case 0:
                            x88 x88Var2 = h88Var.z0;
                            jaa B = jaa.B(x88Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = aec.h(x88Var2.s2).e();
                            w88 w88Var = x88Var2.E1;
                            if (w88Var != null) {
                                storyItem = w88Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(haa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new d41(x88Var2.S0, f73Var2).Q(2131624185, 36, hm.N2(nd6.M0(2131744346, null), -1, 2, new kd((byte) 15), null)).k(true);
                            return;
                        default:
                            x88 x88Var3 = h88Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == aec.h(x88Var3.s2).e()) {
                                te7 te7Var = MediaController.z().R0;
                                te7Var.c.add(0, te7Var.d(document2));
                                te7Var.e();
                            }
                            ConnectionsManager.getInstance(x88Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new d41(x88Var3.S0, f73Var2).Q(2131624058, 36, nd6.M0(2131744348, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            G.b(2131232407, nd6.M0(2131744349, null), new Runnable(this) {
                public final h88 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    f73 f73Var2 = f73Var;
                    TLRPC.Document document2 = document;
                    h88 h88Var = this.b;
                    switch (b) {
                        case 0:
                            x88 x88Var2 = h88Var.z0;
                            jaa B = jaa.B(x88Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = aec.h(x88Var2.s2).e();
                            w88 w88Var = x88Var2.E1;
                            if (w88Var != null) {
                                storyItem = w88Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(haa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new d41(x88Var2.S0, f73Var2).Q(2131624185, 36, hm.N2(nd6.M0(2131744346, null), -1, 2, new kd((byte) 15), null)).k(true);
                            return;
                        default:
                            x88 x88Var3 = h88Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == aec.h(x88Var3.s2).e()) {
                                te7 te7Var = MediaController.z().R0;
                                te7Var.c.add(0, te7Var.d(document2));
                                te7Var.e();
                            }
                            ConnectionsManager.getInstance(x88Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new d41(x88Var3.S0, f73Var2).Q(2131624058, 36, nd6.M0(2131744348, null)).k(true);
                            return;
                    }
                }
            }, false);
            G.a0();
        } else if (y9bVar.e && y9bVar.b != null && y9bVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (y9bVar.b.longValue() > 0L ? 1 : (y9bVar.b.longValue() == 0L ? 0 : -1));
            Long l = y9bVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", y9bVar.d.intValue());
            lfbVar.L(new zv1(bundle));
        } else if (y9bVar.b != null && y9bVar.c != null) {
            ye7.t1(x88Var.s2).P1().f0(y9bVar.c.intValue(), y9bVar.b.longValue(), new kv0(this, y9bVar, lfbVar, f73Var, (byte) 14));
        } else {
            v31 Q = new d41(x88Var.S0, f73Var).Q(2131624012, 36, nd6.M0(2131744286, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        spb spbVar;
        if (!z && !hm.D3(str)) {
            if (i == 0) {
                m11.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                m11.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                m11.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        f73 f73Var = this.y0;
        lfb lfbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                jk.o0(lfbVar.f, str, true, true, false, false, null, null, f73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof kbc) && (spbVar = ((kbc) characterStyle).a) != null && (spbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jk.o0(lfbVar.f, str, true, true, true, z2, null, null, f73Var);
    }
}
