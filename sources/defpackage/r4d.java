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
public final class r4d extends mjc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public bib N;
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
    public j89 e0;
    public String f;
    public boolean h;
    public il4 n;
    public boolean r;
    public m4a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final dy2 J = new dy2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final m69 V = new m69(this, (byte) 1);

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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(f73.h).withEndAction(new ec8((byte) 26, view, z)).start();
    }

    public static boolean f0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !klc.z(user) && !klc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String m0(String str) {
        Uri o1 = z0d.o1(str);
        if ("ton".equalsIgnoreCase(o1.getScheme())) {
            if ("transfer".equalsIgnoreCase(o1.getAuthority()) && o1.getPathSegments().size() == 1) {
                String str2 = o1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!z0d.y0(o1)) {
            return null;
        } else {
            String p1 = z0d.p1(o1);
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
    public final void a0(ArrayList arrayList, kjc kjcVar) {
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
            arrayList.add(zhc.F(bm.M(4.0f)));
            kjcVar.V();
            arrayList.add(zhc.v(fi6.M0(2131742573, null)));
            bib bibVar = this.N;
            zhc zhcVar = new zhc(-1);
            zhcVar.c = bibVar;
            zhcVar.A = 50;
            arrayList.add(zhcVar);
            kjcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(vxb.c0(getThemedColor(vxb.c6), 2, -1));
                    boolean z = fi6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable H = vxb.H(bm.M(46.0f), getThemedColor(vxb.xi));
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
                    frameLayout.addView(imageView, x2f.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    go4.u(16.0f, 2131742651, 1, textView, null);
                    xyb.X(textView, vxb.A6, getResourceProvider());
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
                    frameLayout.addView(textView, x2f.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    xyb.X(this.I, vxb.s6, getResourceProvider());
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
                    frameLayout.addView(textView3, x2f.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new m4d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = fi6.M0(2131742651, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(zhc.F(bm.M(12.0f)));
                kjcVar.V();
                FrameLayout frameLayout2 = this.H;
                zhc zhcVar2 = new zhc(-1);
                zhcVar2.c = frameLayout2;
                zhcVar2.A = 60;
                arrayList.add(zhcVar2);
                kjcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = my6.d0(this.currentAccount).j1;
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
                    arrayList.add(zhc.F(bm.M(f)));
                    kjcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(zhc.v(fi6.M0(2131746012, null)));
                    }
                }
                zhc x = zhc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = bm.s0(user2.first_name, user2.last_name, trim);
                    String p = klc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = bm.s0(o40.j("@", p), null, "@".concat(trim));
                    }
                    x.G = new ut7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(zhc.F(bm.M(f)));
                    kjcVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(zhc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                kjcVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(j32.i(fi6.a0(null, null, 2131742558, lowerCase), fi6.M0(2131745441, null)));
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
        return fi6.M0(i, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        Object obj = zhcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            wl7.a0(i).a.b(new kn0(i, user.id, (byte) 2));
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
        zaVar.k(new k8b(this, (byte) 15));
        bib bibVar = new bib((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.O = n7Var;
        xyb.X(n7Var, vxb.A6, getResourceProvider());
        n7 n7Var2 = this.O;
        tyb K = xyb.K(0.72f, vxb.B6);
        xyb.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(fi6.M0(2131742750, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        bibVar.addView(this.O, x2f.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(fi6.M0(2131742588, null));
        TextView textView2 = this.P;
        int i = vxb.h6;
        xyb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(bm.o());
        this.P.setGravity(17);
        int p1 = vxb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = bm.M(16.0f);
        int p12 = vxb.p1(0.18f, getThemedColor(i));
        xyb.R(textView3, vxb.g0(M, M, M, M, p1, p12, p12), xyb.K(0.1f, i), xyb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new m4d(this, (byte) 2));
        h9f.b(this.P, 0.04f, 1.2f);
        bibVar.addView(this.P, x2f.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new nm6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232704);
        xyb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        xyb.R(this.Q, vxb.c0(vxb.p1(0.12f, getThemedColor(i)), 1, -1), null, xyb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(fi6.M0(2131742560, null));
        this.Q.setOnClickListener(new m4d(this, (byte) 3));
        bibVar.addView(this.Q, x2f.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        l0(false);
        this.N = bibVar;
        m4a m4aVar = new m4a(true);
        this.x = m4aVar;
        m4aVar.a = new fv8(this, (byte) 26);
        getNotificationCenter().b(this.J, ov7.U0);
        my6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        wl7.a0(i2).a.b(new au(i2, 0, new p4d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(bm.M(14.0f), bm.M(10.0f), bm.M(14.0f), bm.M(10.0f));
        int themedColor = getThemedColor(vxb.U6);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.p1(0.0f, themedColor), themedColor, themedColor}));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        o61Var.setRoundRadius(24);
        this.a0 = o61Var;
        o61Var.setText(fi6.M0(2131742707, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new m4d(this, (byte) 1));
        o61 o61Var2 = this.a0;
        if (o61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            o61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, x2f.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, x2f.e(-1, 68, 87));
        p0();
        this.a.h3.O(false);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    public final void g0(String str) {
        String m0 = m0(str);
        if (!this.isFinished && this.O != null && m0 != null) {
            if (m0.startsWith("@")) {
                int i = this.currentAccount;
                ij7.s1(i).a2().a(m0.substring(1), null, new sr0(i, new n4d(this, (byte) 1), (byte) 7));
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
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new xg2(str, sr0Var, (byte) 20), ij7.s1(i2).u3, 0);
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
            z0d.M0(getParentActivity(), this.currentAccount, wallettransaction, new ix1(this, cVar, user, str, (byte) 2), new c9b(this, (byte) 15), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        m41 b0 = m41.b0(this);
        if (str2 == null) {
            str2 = fi6.M0(2131742725, null);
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
                this.e0 = j89.k(this, this.Q, new vb((byte) 15), new n4d(this, (byte) 0), new o4d(this, (byte) 0));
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
                    if (f0(X1) && (((r = klc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = klc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
        j4d j4dVar;
        if (this.e == null) {
            if (user != null) {
                j4dVar = new j4d(user);
            } else {
                j4d j4dVar2 = new j4d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                j4dVar2.B0(str2);
                j4dVar = j4dVar2;
            }
            presentFragment(j4dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            ut7 ut7Var = new ut7(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new yg7(this, ut7Var, (byte) 20));
            } else {
                ut7Var.a(str);
            }
        }
    }

    public final void o0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        j89 j89Var = this.e0;
        if (j89Var != null) {
            if (z) {
                j89Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        j89 j89Var = this.e0;
        if (j89Var != null) {
            j89Var.g();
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
        getNotificationCenter().n(this.J, ov7.U0);
        Runnable runnable = this.L;
        if (runnable != null) {
            bm.r(runnable);
        }
        il4 il4Var = this.n;
        if (il4Var != null) {
            il4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        p0();
    }

    @Override
    public final edd onInsetsInternal(View view, edd eddVar) {
        this.c0 = eddVar.a.f(8).d;
        return super.onInsetsInternal(view, eddVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        j89 j89Var = this.e0;
        if (j89Var != null) {
            j89Var.g();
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
            alertDialog$Builder.a.U = bm.V2(fi6.M0(2131746145, null));
            alertDialog$Builder.j(fi6.M0(2131746942, null), new p4d(this));
            alertDialog$Builder.g(fi6.M0(2131751731, null), null);
            int i2 = vxb.F5;
            alertDialog$Builder.l(2131624120, 72, vxb.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            m69 m69Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(m69Var);
            this.U.addPrimaryClipChangedListener(m69Var);
        }
        l0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(vxb.U6)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{vxb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                vxb.A1(getThemedColor(vxb.xi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
