package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_toncenter_performApiRequest;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class m8d extends lmc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public lnb N;
    public n7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public l61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public ka9 e0;
    public String f;
    public boolean h;
    public mn4 n;
    public boolean r;
    public m6a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ay2 J = new ay2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final m89 V = new m89(this, (byte) 1);

    public static void d0(View view, boolean z, boolean z2) {
        float f;
        float f2;
        view.animate().cancel();
        view.setEnabled(z);
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        int i = 0;
        if (!z2) {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        view.setVisibility(0);
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(a73.h).withEndAction(new n68((byte) 27, view, z)).start();
    }

    public static boolean e0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !moc.z(user) && !moc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String l0(String str) {
        Uri o1 = s4d.o1(str);
        if ("ton".equalsIgnoreCase(o1.getScheme())) {
            if ("transfer".equalsIgnoreCase(o1.getAuthority()) && o1.getPathSegments().size() == 1) {
                String str2 = o1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!s4d.y0(o1)) {
            return null;
        } else {
            String p1 = s4d.p1(o1);
            if (p1 != null) {
                return "@".concat(p1);
            }
            String queryParameter = o1.getQueryParameter("to");
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            if (!queryParameter.startsWith("@") && !queryParameter.matches("[a-zA-Z0-9_]{1,32}")) {
                if (!WalletEngine2.isValidRecipientAddress(queryParameter)) {
                    return null;
                }
                return queryParameter;
            }
            if (queryParameter.startsWith("@")) {
                queryParameter = queryParameter.substring(1);
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            return "@".concat(queryParameter);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        float f;
        ArrayList arrayList2;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.N != null) {
            arrayList.add(ykc.F(bm.M(4.0f)));
            jmcVar.V();
            arrayList.add(ykc.v(wi6.M0(2131742490, null)));
            lnb lnbVar = this.N;
            ykc ykcVar = new ykc(-1);
            ykcVar.c = lnbVar;
            ykcVar.A = 50;
            arrayList.add(ykcVar);
            jmcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(p0c.d0(getThemedColor(p0c.c6), 2, -1));
                    boolean z = wi6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable I = p0c.I(bm.M(46.0f), getThemedColor(p0c.xi));
                    this.Y = I;
                    imageView.setImageDrawable(new jp2(I, getParentActivity().getResources().getDrawable(2131231841).mutate()));
                    int i3 = i2 | 16;
                    if (z) {
                        f2 = 0.0f;
                    } else {
                        f2 = 11.0f;
                    }
                    if (z) {
                        f3 = 11.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    frameLayout.addView(imageView, o6f.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    ho4.u(16.0f, 2131742569, 1, textView, null);
                    r1c.X(textView, p0c.A6, getResourceProvider());
                    textView.setTypeface(bm.o());
                    textView.setSingleLine();
                    textView.setGravity(i2);
                    if (z) {
                        f4 = 16.0f;
                    } else {
                        f4 = 72.0f;
                    }
                    if (z) {
                        f5 = 72.0f;
                    } else {
                        f5 = 16.0f;
                    }
                    frameLayout.addView(textView, o6f.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    r1c.X(this.I, p0c.s6, getResourceProvider());
                    this.I.setSingleLine();
                    this.I.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.I.setGravity(i2);
                    TextView textView3 = this.I;
                    if (z) {
                        f6 = 16.0f;
                    } else {
                        f6 = 72.0f;
                    }
                    if (z) {
                        f7 = 72.0f;
                    } else {
                        f7 = 16.0f;
                    }
                    frameLayout.addView(textView3, o6f.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new h8d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = wi6.M0(2131742569, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(ykc.F(bm.M(12.0f)));
                jmcVar.V();
                FrameLayout frameLayout2 = this.H;
                ykc ykcVar2 = new ykc(-1);
                ykcVar2.c = frameLayout2;
                ykcVar2.A = 60;
                arrayList.add(ykcVar2);
                jmcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = uz6.e0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (e0(Z1) && hashSet.add(Long.valueOf(Z1.id))) {
                        arrayList2.add(Z1);
                    }
                    f8 = f9;
                }
                f = f8;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    TLRPC.User user = (TLRPC.User) obj2;
                    if (hashSet.add(Long.valueOf(user.id))) {
                        arrayList2.add(user);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList2.get(i7);
                i7++;
                TLRPC.User user2 = (TLRPC.User) obj3;
                if (i6 == 0) {
                    arrayList.add(ykc.F(bm.M(f)));
                    jmcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(ykc.v(wi6.M0(2131745962, null)));
                    }
                }
                ykc x = ykc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = bm.s0(user2.first_name, user2.last_name, trim);
                    String p = moc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = bm.s0(o40.j("@", p), null, "@".concat(trim));
                    }
                    x.G = new dv7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(ykc.F(bm.M(f)));
                    jmcVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(ykc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                jmcVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(c32.i(wi6.a0(null, null, 2131742475, lowerCase), wi6.M0(2131745391, null)));
            }
        }
    }

    @Override
    public final CharSequence a0() {
        int i;
        if (this.e == null) {
            i = 2131742470;
        } else {
            i = 2131742368;
        }
        return wi6.M0(i, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            en7.a0(i).a.b(new in0(i, user.id, (byte) 2));
            bm.x1(this.O);
            m0(null, user);
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        boolean z = true;
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        zaVar.g3.r = false;
        zaVar.l(new kab(this, (byte) 17));
        lnb lnbVar = new lnb((byte) 8, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.O = n7Var;
        r1c.X(n7Var, p0c.A6, getResourceProvider());
        n7 n7Var2 = this.O;
        n1c K = r1c.K(0.72f, p0c.B6);
        r1c.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(wi6.M0(2131742669, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        lnbVar.addView(this.O, o6f.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(wi6.M0(2131742506, null));
        TextView textView2 = this.P;
        int i = p0c.h6;
        r1c.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(bm.o());
        this.P.setGravity(17);
        int p1 = p0c.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = bm.M(16.0f);
        int p12 = p0c.p1(0.18f, getThemedColor(i));
        r1c.R(textView3, p0c.h0(M, M, M, M, p1, p12, p12), r1c.K(0.1f, i), r1c.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new h8d(this, (byte) 2));
        cdf.b(this.P, 0.04f, 1.2f);
        lnbVar.addView(this.P, o6f.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new fn6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232708);
        r1c.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        r1c.R(this.Q, p0c.d0(p0c.p1(0.12f, getThemedColor(i)), 1, -1), null, r1c.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(wi6.M0(2131742477, null));
        this.Q.setOnClickListener(new h8d(this, (byte) 3));
        lnbVar.addView(this.Q, o6f.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = lnbVar;
        m6a m6aVar = new m6a(true);
        this.x = m6aVar;
        m6aVar.a = new hm8(this, (byte) 29);
        getNotificationCenter().b(this.J, xw7.U0);
        uz6.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        en7.a0(i2).a.b(new au(i2, 0, new k8d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(bm.M(14.0f), bm.M(10.0f), bm.M(14.0f), bm.M(10.0f));
        int themedColor = getThemedColor(p0c.U6);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, themedColor), themedColor, themedColor}));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.a0 = l61Var;
        l61Var.setText(wi6.M0(2131742625, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new h8d(this, (byte) 1));
        l61 l61Var2 = this.a0;
        if (l61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            l61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, o6f.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, o6f.e(-1, 68, 87));
        this.a.g3.O(false);
        return this.fragmentView;
    }

    public final void f0(String str) {
        String l0 = l0(str);
        if (!this.isFinished && this.O != null && l0 != null) {
            if (l0.startsWith("@")) {
                int i = this.currentAccount;
                pk7.u1(i).c2().a(l0.substring(1), null, new qr0(i, new i8d(this, (byte) 1), (byte) 6));
                return;
            }
            this.O.setText(l0);
            n7 n7Var = this.O;
            n7Var.setSelection(n7Var.length());
            bm.x1(this.O);
            m0(l0, null);
        }
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        qr0 qr0Var = new qr0(this, i, (byte) 7);
        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/dns/records";
        tLMethod_toncenter_performApiRequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new xg2(str, qr0Var, (byte) 20), pk7.u1(i2).u3, 0);
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.A())) {
            if (user != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = user.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            s4d.M0(getParentActivity(), this.currentAccount, wallettransaction, new cx1(this, cVar, user, str, (byte) 2), new bbb(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        j41 b0 = j41.b0(this);
        if (str2 == null) {
            str2 = wi6.M0(2131742643, null);
        }
        b0.f0(str2, false);
    }

    public final void i0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            bm.x1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = ka9.k(this, this.Q, new vb((byte) 15), new i8d(this, (byte) 0), new j8d(this, (byte) 0));
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (!TextUtils.isEmpty(str) && this.y == null && this.E == null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = getMessagesController().K;
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                if (dialog != null && dialog.id > 0) {
                    TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(dialog.id));
                    if (e0(Z1) && (((r = moc.r(Z1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = moc.p(Z1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(Z1.id))) {
                            arrayList.add(Z1);
                        }
                    }
                }
            }
            ArrayList arrayList3 = this.x.e;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TLObject tLObject = (TLObject) obj2;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (e0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.g3.O(true);
                return;
            }
            return;
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.g3.O(true);
        }
    }

    public final void k0(boolean z) {
        if (!this.r && this.O != null && this.Q != null) {
            ClipboardManager clipboardManager = this.U;
            if (clipboardManager != null) {
                this.T = clipboardManager.hasPrimaryClip();
            } else {
                this.T = false;
            }
            q0(z);
        }
    }

    public final void m0(String str, TLRPC.User user) {
        String str2;
        e8d e8dVar;
        if (this.e == null) {
            if (user != null) {
                e8dVar = new e8d(user);
            } else {
                e8d e8dVar2 = new e8d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                e8dVar2.B0(str2);
                e8dVar = e8dVar2;
            }
            presentFragment(e8dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c F = c.F(this.currentAccount);
            dv7 dv7Var = new dv7(this, F, user, false, (byte) 21);
            if (user != null) {
                F.q0(user, new ji7(this, dv7Var, (byte) 20));
            } else {
                dv7Var.a(str);
            }
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.F(this.currentAccount).A();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ka9 ka9Var = this.e0;
        if (ka9Var != null) {
            if (z) {
                ka9Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        ka9 ka9Var = this.e0;
        if (ka9Var != null) {
            ka9Var.g();
            bm.F2(this.e0);
            this.e0 = null;
        }
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        TextView textView = this.P;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.Q;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.J, xw7.U0);
        Runnable runnable = this.L;
        if (runnable != null) {
            bm.r(runnable);
        }
        mn4 mn4Var = this.n;
        if (mn4Var != null) {
            mn4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        p0();
    }

    @Override
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        this.c0 = bhdVar.a.f(8).d;
        return super.onInsetsInternal(view, bhdVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        ka9 ka9Var = this.e0;
        if (ka9Var != null) {
            ka9Var.g();
            bm.F2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                i0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.W2(wi6.M0(2131746095, null));
            alertDialog$Builder.j(wi6.M0(2131746893, null), new k8d(this));
            alertDialog$Builder.g(wi6.M0(2131751728, null), null);
            int i2 = p0c.F5;
            alertDialog$Builder.l(2131624121, 72, p0c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            m89 m89Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(m89Var);
            this.U.addPrimaryClipChangedListener(m89Var);
        }
        k0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(p0c.U6)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{p0c.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                p0c.A1(getThemedColor(p0c.xi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bm.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        p0();
    }

    public final void p0() {
        int max = Math.max(0, this.c0 - this.b0);
        za zaVar = this.a;
        if (zaVar != null) {
            oh0.i(zaVar, getSimpleGlassTopInset(), this.b0, a.getCurrentActionBarHeight(), bm.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(bm.M(14.0f), bm.M(10.0f), bm.M(14.0f), bm.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = bm.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(a73.h).start();
                this.d0 = max;
            }
        }
    }

    public final void q0(boolean z) {
        boolean z2;
        float f;
        if (this.Q != null) {
            boolean z3 = false;
            if (this.O.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && this.T) {
                z3 = true;
            }
            if (this.R != z3 || !z) {
                this.R = z3;
                d0(this.P, z3, z);
            }
            if (this.S != z2 || !z) {
                this.S = z2;
                d0(this.Q, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
            if (this.R) {
                f = 128.0f;
            } else if (this.S) {
                f = 60.0f;
            } else {
                f = 8.0f;
            }
            int M = bm.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
