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
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class f5d extends xjc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public nib N;
    public n7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public o61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public p89 e0;
    public String f;
    public boolean h;
    public ll4 n;
    public boolean r;
    public s4a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final dy2 J = new dy2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final s69 V = new s69(this, (byte) 1);

    public static void e0(View view, boolean z, boolean z2) {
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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(f73.h).withEndAction(new kc8((byte) 26, view, z)).start();
    }

    public static boolean f0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !wlc.z(user) && !wlc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String m0(String str) {
        Uri o1 = m1d.o1(str);
        if ("ton".equalsIgnoreCase(o1.getScheme())) {
            if ("transfer".equalsIgnoreCase(o1.getAuthority()) && o1.getPathSegments().size() == 1) {
                String str2 = o1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!m1d.y0(o1)) {
            return null;
        } else {
            String p1 = m1d.p1(o1);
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
    public final void a0(ArrayList arrayList, vjc vjcVar) {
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
            arrayList.add(kic.F(bm.M(4.0f)));
            vjcVar.V();
            arrayList.add(kic.v(ki6.M0(2131742573, null)));
            nib nibVar = this.N;
            kic kicVar = new kic(-1);
            kicVar.c = nibVar;
            kicVar.A = 50;
            arrayList.add(kicVar);
            vjcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(gyb.c0(getThemedColor(gyb.c6), 2, -1));
                    boolean z = ki6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable H = gyb.H(bm.M(46.0f), getThemedColor(gyb.xi));
                    this.Y = H;
                    imageView.setImageDrawable(new lp2(H, getParentActivity().getResources().getDrawable(2131231837).mutate()));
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
                    frameLayout.addView(imageView, l3f.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    jo4.u(16.0f, 2131742651, 1, textView, null);
                    izb.X(textView, gyb.A6, getResourceProvider());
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
                    frameLayout.addView(textView, l3f.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    izb.X(this.I, gyb.s6, getResourceProvider());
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
                    frameLayout.addView(textView3, l3f.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new a5d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = ki6.M0(2131742651, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(kic.F(bm.M(12.0f)));
                vjcVar.V();
                FrameLayout frameLayout2 = this.H;
                kic kicVar2 = new kic(-1);
                kicVar2.c = frameLayout2;
                kicVar2.A = 60;
                arrayList.add(kicVar2);
                vjcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = sy6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (f0(X1) && hashSet.add(Long.valueOf(X1.id))) {
                        arrayList2.add(X1);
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
                    arrayList.add(kic.F(bm.M(f)));
                    vjcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(kic.v(ki6.M0(2131746012, null)));
                    }
                }
                kic x = kic.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = bm.s0(user2.first_name, user2.last_name, trim);
                    String p = wlc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = bm.s0(o40.j("@", p), null, "@".concat(trim));
                    }
                    x.G = new au7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(kic.F(bm.M(f)));
                    vjcVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(kic.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                vjcVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(j32.i(ki6.a0(null, null, 2131742558, lowerCase), ki6.M0(2131745441, null)));
            }
        }
    }

    @Override
    public final CharSequence b0() {
        int i;
        if (this.e == null) {
            i = 2131742553;
        } else {
            i = 2131742451;
        }
        return ki6.M0(i, null);
    }

    @Override
    public final void c0(kic kicVar, View view) {
        Object obj = kicVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            cm7.a0(i).a.b(new kn0(i, user.id, (byte) 2));
            bm.w1(this.O);
            n0(null, user);
        }
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, bm.M(68.0f));
        this.a.setClipToPadding(false);
        za zaVar = this.a;
        zaVar.h3.r = false;
        zaVar.k(new r8b(this, (byte) 15));
        nib nibVar = new nib((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.O = n7Var;
        izb.X(n7Var, gyb.A6, getResourceProvider());
        n7 n7Var2 = this.O;
        ezb K = izb.K(0.72f, gyb.B6);
        izb.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(ki6.M0(2131742750, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        nibVar.addView(this.O, l3f.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(ki6.M0(2131742588, null));
        TextView textView2 = this.P;
        int i = gyb.h6;
        izb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(bm.o());
        this.P.setGravity(17);
        int p1 = gyb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = bm.M(16.0f);
        int p12 = gyb.p1(0.18f, getThemedColor(i));
        izb.R(textView3, gyb.g0(M, M, M, M, p1, p12, p12), izb.K(0.1f, i), izb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new a5d(this, (byte) 2));
        v9f.b(this.P, 0.04f, 1.2f);
        nibVar.addView(this.P, l3f.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new sm6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232704);
        izb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        izb.R(this.Q, gyb.c0(gyb.p1(0.12f, getThemedColor(i)), 1, -1), null, izb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(ki6.M0(2131742560, null));
        this.Q.setOnClickListener(new a5d(this, (byte) 3));
        nibVar.addView(this.Q, l3f.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        l0(false);
        this.N = nibVar;
        s4a s4aVar = new s4a(true);
        this.x = s4aVar;
        s4aVar.a = new lv8(this, (byte) 26);
        getNotificationCenter().b(this.J, uv7.U0);
        sy6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        cm7.a0(i2).a.b(new au(i2, 0, new d5d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(bm.M(14.0f), bm.M(10.0f), bm.M(14.0f), bm.M(10.0f));
        int themedColor = getThemedColor(gyb.U6);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gyb.p1(0.0f, themedColor), themedColor, themedColor}));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        o61Var.setRoundRadius(24);
        this.a0 = o61Var;
        o61Var.setText(ki6.M0(2131742707, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new a5d(this, (byte) 1));
        o61 o61Var2 = this.a0;
        if (o61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            o61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, l3f.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, l3f.e(-1, 68, 87));
        p0();
        this.a.h3.O(false);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    public final void g0(String str) {
        String m0 = m0(str);
        if (!this.isFinished && this.O != null && m0 != null) {
            if (m0.startsWith("@")) {
                int i = this.currentAccount;
                oj7.s1(i).a2().a(m0.substring(1), null, new sr0(i, new b5d(this, (byte) 1), (byte) 7));
                return;
            }
            this.O.setText(m0);
            n7 n7Var = this.O;
            n7Var.setSelection(n7Var.length());
            bm.w1(this.O);
            n0(m0, null);
        }
    }

    public final void h0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        sr0 sr0Var = new sr0(this, i, (byte) 8);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new xg2(str, sr0Var, (byte) 20), oj7.s1(i2).u3, 0);
    }

    public final void i0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.y())) {
            if (user != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = user.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            m1d.M0(getParentActivity(), this.currentAccount, wallettransaction, new jx1(this, cVar, user, str, (byte) 2), new i9b(this, (byte) 15), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        m41 b0 = m41.b0(this);
        if (str2 == null) {
            str2 = ki6.M0(2131742725, null);
        }
        b0.f0(str2, false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            bm.w1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = p89.k(this, this.Q, new vb((byte) 15), new b5d(this, (byte) 0), new c5d(this, (byte) 0));
            }
        }
    }

    public final void k0(String str) {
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
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                    if (f0(X1) && (((r = wlc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = wlc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(X1.id))) {
                            arrayList.add(X1);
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
                    if (f0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
                return;
            }
            return;
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.h3.O(true);
        }
    }

    public final void l0(boolean z) {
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

    public final void n0(String str, TLRPC.User user) {
        String str2;
        x4d x4dVar;
        if (this.e == null) {
            if (user != null) {
                x4dVar = new x4d(user);
            } else {
                x4d x4dVar2 = new x4d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                x4dVar2.B0(str2);
                x4dVar = x4dVar2;
            }
            presentFragment(x4dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            au7 au7Var = new au7(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new eh7(this, au7Var, (byte) 20));
            } else {
                au7Var.a(str);
            }
        }
    }

    public final void o0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        p89 p89Var = this.e0;
        if (p89Var != null) {
            if (z) {
                p89Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        p89 p89Var = this.e0;
        if (p89Var != null) {
            p89Var.g();
            bm.E2(this.e0);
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
        getNotificationCenter().n(this.J, uv7.U0);
        Runnable runnable = this.L;
        if (runnable != null) {
            bm.r(runnable);
        }
        ll4 ll4Var = this.n;
        if (ll4Var != null) {
            ll4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        p0();
    }

    @Override
    public final rdd onInsetsInternal(View view, rdd rddVar) {
        this.c0 = rddVar.a.f(8).d;
        return super.onInsetsInternal(view, rddVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        p89 p89Var = this.e0;
        if (p89Var != null) {
            p89Var.g();
            bm.E2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                j0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.V2(ki6.M0(2131746145, null));
            alertDialog$Builder.j(ki6.M0(2131746942, null), new d5d(this));
            alertDialog$Builder.g(ki6.M0(2131751731, null), null);
            int i2 = gyb.F5;
            alertDialog$Builder.l(2131624120, 72, gyb.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            s69 s69Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(s69Var);
            this.U.addPrimaryClipChangedListener(s69Var);
        }
        l0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(gyb.U6)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{gyb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                gyb.A1(getThemedColor(gyb.xi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0() {
        int max = Math.max(0, this.c0 - this.b0);
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.setPadding(0, 0, 0, bm.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(bm.M(14.0f), bm.M(10.0f), bm.M(14.0f), bm.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = bm.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(f73.h).start();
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
                e0(this.P, z3, z);
            }
            if (this.S != z2 || !z) {
                this.S = z2;
                e0(this.Q, z2, z);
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
}
