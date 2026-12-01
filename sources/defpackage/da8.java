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
public final class da8 extends ecb {
    public final khb x0;
    public final d73 y0;
    public final ua8 z0;

    public da8(ua8 ua8Var, Context context, d73 d73Var, khb khbVar, d73 d73Var2) {
        super(context, d73Var);
        this.z0 = ua8Var;
        this.x0 = khbVar;
        this.y0 = d73Var2;
    }

    @Override
    public final void F(gm gmVar) {
        if (gmVar != null) {
            ua8 ua8Var = this.z0;
            if (ua8Var.G1 != null) {
                TLRPC.Document document = gmVar.document;
                if (document == null) {
                    document = vl.e(ua8Var.s2, gmVar.documentId);
                }
                if (document != null) {
                    z98 z98Var = ua8Var.S0;
                    d73 d73Var = this.y0;
                    h31 h = new p31(z98Var, d73Var).h(document, 2, new iq7(this, this.x0, d73Var, (byte) 2));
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
        khb khbVar = this.x0;
        e eVar = khbVar.f;
        boolean z = characterStyle instanceof jdc;
        ua8 ua8Var = this.z0;
        if (z) {
            TLRPC.User X1 = fg7.s1(ua8Var.s2).X1(Utilities.A(((jdc) characterStyle).getURL()));
            if (X1 != null) {
                fg7.s1(ua8Var.s2).I3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof gdc) {
            String url = ((gdc) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    khbVar.L(new th5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                khbVar.L(new jp6(bundle, null));
                return;
            }
            String c = y01.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    fg7.s1(ua8Var.s2).H3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof idc);
        } else if (characterStyle instanceof fdc) {
            ((fdc) characterStyle).a();
            new p31(ua8Var.S0, this.y0).i(ue6.M0(2131743839, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, lbb lbbVar) {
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
        yx0 yx0Var = new yx0(1, (vsb) d73Var, context, false);
        yx0Var.G();
        yx0Var.O = str;
        yx0Var.P = false;
        yx0Var.Q = true;
        ua8 ua8Var = this.z0;
        ta8 ta8Var = ua8Var.E1;
        CharSequence[] charSequenceArr = (ta8Var == null || ta8Var.a()) ? new CharSequence[]{ue6.M0(2131747536, null), ue6.M0(2131751724, null)} : new CharSequence[]{ue6.M0(2131747536, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                da8 da8Var = da8.this;
                if (i == 0) {
                    da8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    gl.g(url);
                    new p31(da8Var.z0.S0, d73Var).k(false).j();
                }
            }
        };
        yx0Var.L = charSequenceArr;
        yx0Var.K = onClickListener;
        yx0Var.G0 = new o1(lbbVar, (byte) 29);
        yx0Var.H(zsb.v0(zsb.h5, d73Var));
        ((bhb) ua8Var.G1).h(yx0Var);
    }

    @Override
    public final void I(zbb zbbVar) {
        if (zbbVar == null) {
            return;
        }
        final TLRPC.Document document = zbbVar.g;
        ua8 ua8Var = this.z0;
        khb khbVar = this.x0;
        final d73 d73Var = this.y0;
        if (document != null) {
            hx5 I = hx5.I(khbVar.w, d73Var, ua8Var.A0);
            I.i = (byte) 3;
            I.d0(-gl.M(8.0f), 0.0f);
            I.l(2131232359, ue6.M0(2131744371, null), new Runnable(this) {
                public final da8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    d73 d73Var2 = d73Var;
                    TLRPC.Document document2 = document;
                    da8 da8Var = this.b;
                    switch (b) {
                        case 0:
                            ua8 ua8Var2 = da8Var.z0;
                            kca B = kca.B(ua8Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = yfc.h(ua8Var2.s2).e();
                            ta8 ta8Var = ua8Var2.E1;
                            if (ta8Var != null) {
                                storyItem = ta8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(ica.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new p31(ua8Var2.S0, d73Var2).Q(2131624187, 36, gl.O2(ue6.M0(2131744370, null), -1, 2, new jc((byte) 15), null)).k(true);
                            return;
                        default:
                            ua8 ua8Var3 = da8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == yfc.h(ua8Var3.s2).e()) {
                                ag7 ag7Var = MediaController.z().R0;
                                ag7Var.c.add(0, ag7Var.d(document2));
                                ag7Var.e();
                            }
                            ConnectionsManager.getInstance(ua8Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new p31(ua8Var3.S0, d73Var2).Q(2131624058, 36, ue6.M0(2131744372, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232409, ue6.M0(2131744373, null), new Runnable(this) {
                public final da8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    d73 d73Var2 = d73Var;
                    TLRPC.Document document2 = document;
                    da8 da8Var = this.b;
                    switch (b) {
                        case 0:
                            ua8 ua8Var2 = da8Var.z0;
                            kca B = kca.B(ua8Var2.s2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = yfc.h(ua8Var2.s2).e();
                            ta8 ta8Var = ua8Var2.E1;
                            if (ta8Var != null) {
                                storyItem = ta8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(ica.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new p31(ua8Var2.S0, d73Var2).Q(2131624187, 36, gl.O2(ue6.M0(2131744370, null), -1, 2, new jc((byte) 15), null)).k(true);
                            return;
                        default:
                            ua8 ua8Var3 = da8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == yfc.h(ua8Var3.s2).e()) {
                                ag7 ag7Var = MediaController.z().R0;
                                ag7Var.c.add(0, ag7Var.d(document2));
                                ag7Var.e();
                            }
                            ConnectionsManager.getInstance(ua8Var3.s2).sendRequest(tL_account_saveMusic, null);
                            new p31(ua8Var3.S0, d73Var2).Q(2131624058, 36, ue6.M0(2131744372, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (zbbVar.e && zbbVar.b != null && zbbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (zbbVar.b.longValue() > 0L ? 1 : (zbbVar.b.longValue() == 0L ? 0 : -1));
            Long l = zbbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", zbbVar.d.intValue());
            khbVar.L(new ov1(bundle));
        } else if (zbbVar.b != null && zbbVar.c != null) {
            fg7.s1(ua8Var.s2).O1().f0(zbbVar.c.intValue(), zbbVar.b.longValue(), new wu0(this, zbbVar, khbVar, d73Var, (byte) 14));
        } else {
            h31 Q = new p31(ua8Var.S0, d73Var).Q(2131624012, 36, ue6.M0(2131744310, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        rrb rrbVar;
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
        khb khbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                ij.o0(khbVar.f, str, true, true, false, false, null, null, d73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof idc) && (rrbVar = ((idc) characterStyle).a) != null && (rrbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ij.o0(khbVar.f, str, true, true, true, z2, null, null, d73Var);
    }
}
