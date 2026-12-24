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
public final class um8 extends xqb {
    public final lwb A0;
    public final cb3 B0;
    public final jn8 C0;

    public um8(jn8 jn8Var, Context context, cb3 cb3Var, lwb lwbVar, cb3 cb3Var2) {
        super(context, cb3Var);
        this.C0 = jn8Var;
        this.A0 = lwbVar;
        this.B0 = cb3Var2;
    }

    @Override
    public final void F(co coVar) {
        if (coVar != null) {
            jn8 jn8Var = this.C0;
            if (jn8Var.u1 != null) {
                TLRPC.Document document = coVar.document;
                if (document == null) {
                    document = rn.e(jn8Var.g2, coVar.documentId);
                }
                if (document != null) {
                    qm8 qm8Var = jn8Var.G0;
                    cb3 cb3Var = this.B0;
                    w51 h = new d61(qm8Var, cb3Var).h(document, 2, new n18(this, this.A0, cb3Var, (byte) 2));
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
        lwb lwbVar = this.A0;
        e eVar = lwbVar.f;
        boolean z = characterStyle instanceof otc;
        jn8 jn8Var = this.C0;
        if (z) {
            TLRPC.User a2 = pq7.v1(jn8Var.g2).a2(Utilities.A(((otc) characterStyle).getURL()));
            if (a2 != null) {
                pq7.v1(jn8Var.g2).N3(a2, null, eVar, 0);
            }
        } else if (characterStyle instanceof ltc) {
            String url = ((ltc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    lwbVar.L(new fr5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                lwbVar.L(new f07(bundle, null));
                return;
            }
            String c = m31.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    pq7.v1(jn8Var.g2).M3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof ntc);
        } else if (characterStyle instanceof ktc) {
            ((ktc) characterStyle).a();
            new d61(jn8Var.G0, this.B0).i(xo6.M0(2131743640, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, adb adbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = m31.x(parse, null, null, m31.a(parse.getHost()), null);
            } catch (Exception e) {
                tk4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            tk4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final cb3 cb3Var = this.B0;
        i01 i01Var = new i01(1, (h8c) cb3Var, context, false);
        i01Var.E();
        i01Var.R = str;
        i01Var.S = false;
        i01Var.T = true;
        jn8 jn8Var = this.C0;
        in8 in8Var = jn8Var.s1;
        CharSequence[] charSequenceArr = (in8Var == null || in8Var.a()) ? new CharSequence[]{xo6.M0(2131747379, null), xo6.M0(2131751690, null)} : new CharSequence[]{xo6.M0(2131747379, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                um8 um8Var = um8.this;
                if (i == 0) {
                    um8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    cn.g(url);
                    new d61(um8Var.C0.G0, cb3Var).k(false).j();
                }
            }
        };
        i01Var.O = charSequenceArr;
        i01Var.N = onClickListener;
        i01Var.J0 = new n1(adbVar, (byte) 29);
        i01Var.F(l8c.u0(l8c.b5, cb3Var));
        ((cwb) jn8Var.u1).h(i01Var);
    }

    @Override
    public final void I(sqb sqbVar) {
        if (sqbVar == null) {
            return;
        }
        final TLRPC.Document document = sqbVar.g;
        jn8 jn8Var = this.C0;
        lwb lwbVar = this.A0;
        final cb3 cb3Var = this.B0;
        if (document != null) {
            g76 I = g76.I(lwbVar.w, cb3Var, jn8Var.o0);
            I.i = (byte) 3;
            I.d0(-cn.M(8.0f), 0.0f);
            I.l(2131232366, xo6.M0(2131744172, null), new Runnable(this) {
                public final um8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    cb3 cb3Var2 = cb3Var;
                    TLRPC.Document document2 = document;
                    um8 um8Var = this.b;
                    switch (b) {
                        case 0:
                            jn8 jn8Var2 = um8Var.C0;
                            eqa B = eqa.B(jn8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = hwc.h(jn8Var2.g2).e();
                            in8 in8Var = jn8Var2.s1;
                            if (in8Var != null) {
                                storyItem = in8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(cqa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new d61(jn8Var2.G0, cb3Var2).Q(2131624202, 36, cn.R2(xo6.M0(2131744171, null), -1, 2, new wd((byte) 15), null)).k(true);
                            return;
                        default:
                            jn8 jn8Var3 = um8Var.C0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == hwc.h(jn8Var3.g2).e()) {
                                kq7 kq7Var = MediaController.x().U0;
                                kq7Var.c.add(0, kq7Var.d(document2));
                                kq7Var.e();
                            }
                            ConnectionsManager.getInstance(jn8Var3.g2).sendRequest(tLMethod_account_saveMusic, null);
                            new d61(jn8Var3.G0, cb3Var2).Q(2131624074, 36, xo6.M0(2131744173, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232416, xo6.M0(2131744174, null), new Runnable(this) {
                public final um8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    cb3 cb3Var2 = cb3Var;
                    TLRPC.Document document2 = document;
                    um8 um8Var = this.b;
                    switch (b) {
                        case 0:
                            jn8 jn8Var2 = um8Var.C0;
                            eqa B = eqa.B(jn8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = hwc.h(jn8Var2.g2).e();
                            in8 in8Var = jn8Var2.s1;
                            if (in8Var != null) {
                                storyItem = in8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(cqa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new d61(jn8Var2.G0, cb3Var2).Q(2131624202, 36, cn.R2(xo6.M0(2131744171, null), -1, 2, new wd((byte) 15), null)).k(true);
                            return;
                        default:
                            jn8 jn8Var3 = um8Var.C0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == hwc.h(jn8Var3.g2).e()) {
                                kq7 kq7Var = MediaController.x().U0;
                                kq7Var.c.add(0, kq7Var.d(document2));
                                kq7Var.e();
                            }
                            ConnectionsManager.getInstance(jn8Var3.g2).sendRequest(tLMethod_account_saveMusic, null);
                            new d61(jn8Var3.G0, cb3Var2).Q(2131624074, 36, xo6.M0(2131744173, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (sqbVar.e && sqbVar.b != null && sqbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (sqbVar.b.longValue() > 0L ? 1 : (sqbVar.b.longValue() == 0L ? 0 : -1));
            Long l = sqbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", sqbVar.d.intValue());
            lwbVar.L(new yx1(bundle));
        } else if (sqbVar.b != null && sqbVar.c != null) {
            pq7.v1(jn8Var.g2).R1().f0(sqbVar.c.intValue(), sqbVar.b.longValue(), new gx0(this, sqbVar, lwbVar, cb3Var, (byte) 15));
        } else {
            w51 Q = new d61(jn8Var.G0, cb3Var).Q(2131624012, 36, xo6.M0(2131744111, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        c7c c7cVar;
        if (!z && !cn.H3(str)) {
            if (i == 0) {
                m31.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                m31.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                m31.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        cb3 cb3Var = this.B0;
        lwb lwbVar = this.A0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                el.o0(lwbVar.f, str, true, true, false, false, null, null, cb3Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof ntc) && (c7cVar = ((ntc) characterStyle).a) != null && (c7cVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        el.o0(lwbVar.f, str, true, true, true, z2, null, null, cb3Var);
    }
}
