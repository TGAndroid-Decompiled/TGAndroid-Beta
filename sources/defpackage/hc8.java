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
public final class hc8 extends qeb {
    public final ujb x0;
    public final w73 y0;
    public final wc8 z0;

    public hc8(wc8 wc8Var, Context context, w73 w73Var, ujb ujbVar, w73 w73Var2) {
        super(context, w73Var);
        this.z0 = wc8Var;
        this.x0 = ujbVar;
        this.y0 = w73Var2;
    }

    @Override
    public final void F(pm pmVar) {
        if (pmVar != null) {
            wc8 wc8Var = this.z0;
            if (wc8Var.K1 != null) {
                TLRPC.Document document = pmVar.document;
                if (document == null) {
                    document = em.e(wc8Var.w2, pmVar.documentId);
                }
                if (document != null) {
                    dc8 dc8Var = wc8Var.W0;
                    w73 w73Var = this.y0;
                    u31 h = new c41(dc8Var, w73Var).h(document, 2, new xr7(this, this.x0, w73Var, (byte) 2));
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
        ujb ujbVar = this.x0;
        e eVar = ujbVar.f;
        boolean z = characterStyle instanceof yfc;
        wc8 wc8Var = this.z0;
        if (z) {
            TLRPC.User X1 = kh7.s1(wc8Var.w2).X1(Utilities.A(((yfc) characterStyle).getURL()));
            if (X1 != null) {
                kh7.s1(wc8Var.w2).J3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof vfc) {
            String url = ((vfc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    ujbVar.L(new xi5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                ujbVar.L(new pq6(bundle, null));
                return;
            }
            String c = l11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    kh7.s1(wc8Var.w2).I3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof xfc);
        } else if (characterStyle instanceof ufc) {
            ((ufc) characterStyle).a();
            new c41(wc8Var.W0, this.y0).i(ag6.M0(2131743788, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, icb icbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = l11.x(parse, null, null, l11.a(parse.getHost()), null);
            } catch (Exception e) {
                ef4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ef4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final w73 w73Var = this.y0;
        ly0 ly0Var = new ly0(1, (hvb) w73Var, context, false);
        ly0Var.F();
        ly0Var.O = str;
        ly0Var.P = false;
        ly0Var.Q = true;
        wc8 wc8Var = this.z0;
        vc8 vc8Var = wc8Var.I1;
        CharSequence[] charSequenceArr = (vc8Var == null || vc8Var.a()) ? new CharSequence[]{ag6.M0(2131747491, null), ag6.M0(2131751724, null)} : new CharSequence[]{ag6.M0(2131747491, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                hc8 hc8Var = hc8.this;
                if (i == 0) {
                    hc8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    pl.g(url);
                    new c41(hc8Var.z0.W0, w73Var).k(false).j();
                }
            }
        };
        ly0Var.L = charSequenceArr;
        ly0Var.K = onClickListener;
        ly0Var.G0 = new o1(icbVar, (byte) 29);
        ly0Var.G(lvb.v0(lvb.h5, w73Var));
        ((ljb) wc8Var.K1).h(ly0Var);
    }

    @Override
    public final void I(leb lebVar) {
        if (lebVar == null) {
            return;
        }
        final TLRPC.Document document = lebVar.g;
        wc8 wc8Var = this.z0;
        ujb ujbVar = this.x0;
        final w73 w73Var = this.y0;
        if (document != null) {
            ny5 I = ny5.I(ujbVar.w, w73Var, wc8Var.E0);
            I.i = (byte) 3;
            I.d0(-pl.M(8.0f), 0.0f);
            I.l(2131232359, ag6.M0(2131744320, null), new Runnable(this) {
                public final hc8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    w73 w73Var2 = w73Var;
                    TLRPC.Document document2 = document;
                    hc8 hc8Var = this.b;
                    switch (b) {
                        case 0:
                            wc8 wc8Var2 = hc8Var.z0;
                            kea B = kea.B(wc8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = nic.h(wc8Var2.w2).e();
                            vc8 vc8Var = wc8Var2.I1;
                            if (vc8Var != null) {
                                storyItem = vc8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(iea.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new c41(wc8Var2.W0, w73Var2).Q(2131624187, 36, pl.P2(ag6.M0(2131744319, null), -1, 2, new sc((byte) 15), null)).k(true);
                            return;
                        default:
                            wc8 wc8Var3 = hc8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == nic.h(wc8Var3.w2).e()) {
                                fh7 fh7Var = MediaController.z().R0;
                                fh7Var.c.add(0, fh7Var.d(document2));
                                fh7Var.e();
                            }
                            ConnectionsManager.getInstance(wc8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new c41(wc8Var3.W0, w73Var2).Q(2131624058, 36, ag6.M0(2131744321, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232409, ag6.M0(2131744322, null), new Runnable(this) {
                public final hc8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    w73 w73Var2 = w73Var;
                    TLRPC.Document document2 = document;
                    hc8 hc8Var = this.b;
                    switch (b) {
                        case 0:
                            wc8 wc8Var2 = hc8Var.z0;
                            kea B = kea.B(wc8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = nic.h(wc8Var2.w2).e();
                            vc8 vc8Var = wc8Var2.I1;
                            if (vc8Var != null) {
                                storyItem = vc8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(iea.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new c41(wc8Var2.W0, w73Var2).Q(2131624187, 36, pl.P2(ag6.M0(2131744319, null), -1, 2, new sc((byte) 15), null)).k(true);
                            return;
                        default:
                            wc8 wc8Var3 = hc8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == nic.h(wc8Var3.w2).e()) {
                                fh7 fh7Var = MediaController.z().R0;
                                fh7Var.c.add(0, fh7Var.d(document2));
                                fh7Var.e();
                            }
                            ConnectionsManager.getInstance(wc8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new c41(wc8Var3.W0, w73Var2).Q(2131624058, 36, ag6.M0(2131744321, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (lebVar.e && lebVar.b != null && lebVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (lebVar.b.longValue() > 0L ? 1 : (lebVar.b.longValue() == 0L ? 0 : -1));
            Long l = lebVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", lebVar.d.intValue());
            ujbVar.L(new bw1(bundle));
        } else if (lebVar.b != null && lebVar.c != null) {
            kh7.s1(wc8Var.w2).O1().f0(lebVar.c.intValue(), lebVar.b.longValue(), new jv0(this, lebVar, ujbVar, w73Var, (byte) 15));
        } else {
            u31 Q = new c41(wc8Var.W0, w73Var).Q(2131624012, 36, ag6.M0(2131744259, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        cub cubVar;
        if (!z && !pl.F3(str)) {
            if (i == 0) {
                l11.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                l11.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                l11.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        w73 w73Var = this.y0;
        ujb ujbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                rj.o0(ujbVar.f, str, true, true, false, false, null, null, w73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof xfc) && (cubVar = ((xfc) characterStyle).a) != null && (cubVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        rj.o0(ujbVar.f, str, true, true, true, z2, null, null, w73Var);
    }
}
