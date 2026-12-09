package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;
public final class ha8 extends WebViewClient {
    public final byte a;
    public final Context b;
    public final p c;

    public ha8(p pVar, Context context, byte b) {
        this.a = b;
        this.c = pVar;
        this.b = context;
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                super.onPageFinished(webView, str);
                pVar.A0 = false;
                pVar.N0(true, false);
                pVar.Q0();
                return;
            default:
                super.onPageFinished(webView, str);
                pVar.A0 = false;
                pVar.N0(true, false);
                pVar.Q0();
                return;
        }
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        p pVar = this.c;
        switch (b) {
            case 0:
                try {
                    if (!bm.N1(pVar.getParentActivity())) {
                        return true;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pVar.Z0, pVar.getParentActivity());
                    de deVar = alertDialog$Builder.a;
                    deVar.S = kh6.M0(2131752062, null);
                    deVar.U = bm.Q2(kh6.M0(2131752063, null), -1, 0, new o28(this, (byte) 10), null);
                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                    alertDialog$Builder.o();
                    return true;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return false;
                }
            default:
                try {
                    if (!bm.N1(pVar.getParentActivity())) {
                        return true;
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, pVar.Z0, pVar.getParentActivity());
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = kh6.M0(2131752062, null);
                    deVar2.U = bm.Q2(kh6.M0(2131752063, null), -1, 0, new o28(this, (byte) 12), null);
                    alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                    alertDialog$Builder2.o();
                    return true;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return false;
                }
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        boolean z;
        Uri parse;
        byte b = this.a;
        Context context = this.b;
        boolean z2 = false;
        p pVar = this.c;
        switch (b) {
            case 0:
                try {
                    Uri parse2 = Uri.parse(str);
                    if ("t.me".equals(parse2.getHost())) {
                        pVar.i0();
                    } else if (!p.i1.contains(parse2.getScheme())) {
                        if (p.h1.contains(parse2.getScheme())) {
                            return false;
                        }
                        try {
                            if (pVar.getParentActivity() != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                pVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse2), 210);
                            }
                        } catch (ActivityNotFoundException unused) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = pVar.q0;
                            deVar.U = kh6.M0(2131747095, null);
                            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                            alertDialog$Builder.o();
                        }
                    }
                    return true;
                } catch (Exception unused2) {
                    return false;
                }
            default:
                pVar.E = !str.equals(pVar.y);
                try {
                    parse = Uri.parse(str);
                } catch (Exception unused3) {
                }
                if ("t.me".equals(parse.getHost())) {
                    pVar.i0();
                    return true;
                } else if (p.i1.contains(parse.getScheme())) {
                    return true;
                } else {
                    if (!p.h1.contains(parse.getScheme())) {
                        try {
                            if (pVar.getParentActivity() != null) {
                                z2 = true;
                            }
                            if (!z2) {
                                return true;
                            }
                            pVar.getParentActivity().startActivityForResult(new Intent("android.intent.action.VIEW", parse), 210);
                            return true;
                        } catch (ActivityNotFoundException unused4) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = pVar.q0;
                            deVar2.U = kh6.M0(2131747095, null);
                            alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                            alertDialog$Builder2.o();
                            return true;
                        }
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
        }
    }
}
