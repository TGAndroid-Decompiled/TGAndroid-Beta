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
import org.telegram.ui.ActionBar.e;
public final class ib8 extends v9b {
    public final efb A0;
    public final j63 B0;
    public final xb8 C0;

    public ib8(xb8 xb8Var, Context context, j63 j63Var, efb efbVar, j63 j63Var2) {
        super(context, j63Var);
        this.C0 = xb8Var;
        this.A0 = efbVar;
        this.B0 = j63Var2;
    }

    @Override
    public final void F(pn pnVar) {
        if (pnVar != null) {
            xb8 xb8Var = this.C0;
            if (xb8Var.u1 != null) {
                TLRPC.Document document = pnVar.document;
                if (document == null) {
                    document = en.e(xb8Var.g2, pnVar.documentId);
                }
                if (document != null) {
                    eb8 eb8Var = xb8Var.G0;
                    j63 j63Var = this.B0;
                    c41 h = new j41(eb8Var, j63Var).h(document, 2, new av6(this, this.A0, j63Var, (byte) 5));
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
        efb efbVar = this.A0;
        e eVar = efbVar.f;
        boolean z = characterStyle instanceof hff;
        xb8 xb8Var = this.C0;
        if (z) {
            s8d b2 = gg7.w1(xb8Var.g2).b2(Utilities.B(((hff) characterStyle).getURL()));
            if (b2 != null) {
                gg7.w1(xb8Var.g2).N3(b2, null, eVar, 0);
            }
        } else if (characterStyle instanceof eff) {
            String url = ((eff) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    efbVar.L(new hi5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                efbVar.L(new jq6(bundle, null));
                return;
            }
            String c = j4h.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    gg7.w1(xb8Var.g2).M3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof gff);
        } else if (characterStyle instanceof dff) {
            ((dff) characterStyle).a();
            new j41(xb8Var.G0, this.B0).i(rf6.M0(2131743607, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, jva jvaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = j4h.x(parse, null, null, j4h.a(parse.getHost()), null);
            } catch (Exception e) {
                qe4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            qe4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final j63 j63Var = this.B0;
        sy0 sy0Var = new sy0(1, (wue) j63Var, context, false);
        sy0Var.D();
        sy0Var.R = str;
        sy0Var.S = false;
        sy0Var.T = true;
        xb8 xb8Var = this.C0;
        wb8 wb8Var = xb8Var.s1;
        CharSequence[] charSequenceArr = (wb8Var == null || wb8Var.a()) ? new CharSequence[]{rf6.M0(2131747349, null), rf6.M0(2131751690, null)} : new CharSequence[]{rf6.M0(2131747349, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                ib8 ib8Var = ib8.this;
                if (i == 0) {
                    ib8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    pm.g(url);
                    new j41(ib8Var.C0.G0, j63Var).k(false).j();
                }
            }
        };
        sy0Var.O = charSequenceArr;
        sy0Var.N = onClickListener;
        sy0Var.J0 = new n1(jvaVar, (byte) 29);
        sy0Var.E(ave.u0(ave.b5, j63Var));
        ((web) xb8Var.u1).h(sy0Var);
    }

    @Override
    public final void I(q9b q9bVar) {
        if (q9bVar == null) {
            return;
        }
        final TLRPC.Document document = q9bVar.g;
        xb8 xb8Var = this.C0;
        efb efbVar = this.A0;
        final j63 j63Var = this.B0;
        if (document != null) {
            wx5 I = wx5.I(efbVar.w, j63Var, xb8Var.o0);
            I.i = (byte) 3;
            I.d0(-pm.M(8.0f), 0.0f);
            I.l(2131232366, rf6.M0(2131744140, null), new Runnable(this) {
                public final ib8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    e0d e0dVar;
                    byte b = r4;
                    j63 j63Var2 = j63Var;
                    TLRPC.Document document2 = document;
                    ib8 ib8Var = this.b;
                    switch (b) {
                        case 0:
                            xb8 xb8Var2 = ib8Var.C0;
                            hba B = hba.B(xb8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = zhf.h(xb8Var2.g2).e();
                            wb8 wb8Var = xb8Var2.s1;
                            if (wb8Var != null) {
                                e0dVar = wb8Var.a;
                            } else {
                                e0dVar = null;
                            }
                            B.q0(fba.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, e0dVar, null, false));
                            new j41(xb8Var2.G0, j63Var2).Q(2131624202, 36, pm.S2(rf6.M0(2131744139, null), -1, 2, new ud((byte) 15), null)).k(true);
                            return;
                        default:
                            xb8 xb8Var3 = ib8Var.C0;
                            ?? tLMethod = new TLMethod();
                            d1c d1cVar = new d1c((byte) 0);
                            tLMethod.id = d1cVar;
                            d1cVar.id = document2.id;
                            d1cVar.access_hash = document2.access_hash;
                            d1cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == zhf.h(xb8Var3.g2).e()) {
                                bg7 bg7Var = MediaController.x().U0;
                                bg7Var.c.add(0, bg7Var.d(document2));
                                bg7Var.e();
                            }
                            ConnectionsManager.getInstance(xb8Var3.g2).sendRequest(tLMethod, null);
                            new j41(xb8Var3.G0, j63Var2).Q(2131624074, 36, rf6.M0(2131744141, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232416, rf6.M0(2131744142, null), new Runnable(this) {
                public final ib8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    e0d e0dVar;
                    byte b = r4;
                    j63 j63Var2 = j63Var;
                    TLRPC.Document document2 = document;
                    ib8 ib8Var = this.b;
                    switch (b) {
                        case 0:
                            xb8 xb8Var2 = ib8Var.C0;
                            hba B = hba.B(xb8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = zhf.h(xb8Var2.g2).e();
                            wb8 wb8Var = xb8Var2.s1;
                            if (wb8Var != null) {
                                e0dVar = wb8Var.a;
                            } else {
                                e0dVar = null;
                            }
                            B.q0(fba.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, e0dVar, null, false));
                            new j41(xb8Var2.G0, j63Var2).Q(2131624202, 36, pm.S2(rf6.M0(2131744139, null), -1, 2, new ud((byte) 15), null)).k(true);
                            return;
                        default:
                            xb8 xb8Var3 = ib8Var.C0;
                            ?? tLMethod = new TLMethod();
                            d1c d1cVar = new d1c((byte) 0);
                            tLMethod.id = d1cVar;
                            d1cVar.id = document2.id;
                            d1cVar.access_hash = document2.access_hash;
                            d1cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == zhf.h(xb8Var3.g2).e()) {
                                bg7 bg7Var = MediaController.x().U0;
                                bg7Var.c.add(0, bg7Var.d(document2));
                                bg7Var.e();
                            }
                            ConnectionsManager.getInstance(xb8Var3.g2).sendRequest(tLMethod, null);
                            new j41(xb8Var3.G0, j63Var2).Q(2131624074, 36, rf6.M0(2131744141, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (q9bVar.e && q9bVar.b != null && q9bVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (q9bVar.b.longValue() > 0L ? 1 : (q9bVar.b.longValue() == 0L ? 0 : -1));
            Long l = q9bVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", q9bVar.d.intValue());
            efbVar.L(new wu1(bundle));
        } else if (q9bVar.b != null && q9bVar.c != null) {
            gg7.w1(xb8Var.g2).S1().f0(q9bVar.c.intValue(), q9bVar.b.longValue(), new qv0(this, q9bVar, efbVar, j63Var, (byte) 15));
        } else {
            c41 Q = new j41(xb8Var.G0, j63Var).Q(2131624012, 36, rf6.M0(2131744078, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        qte qteVar;
        if (!z && !pm.I3(str)) {
            if (i == 0) {
                j4h.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                j4h.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                j4h.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        j63 j63Var = this.B0;
        efb efbVar = this.A0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                sk.o0(efbVar.f, str, true, true, false, false, null, null, j63Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof gff) && (qteVar = ((gff) characterStyle).a) != null && (qteVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        sk.o0(efbVar.f, str, true, true, true, z2, null, null, j63Var);
    }
}
