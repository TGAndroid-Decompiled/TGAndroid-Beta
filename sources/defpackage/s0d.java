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
public final class s0d extends nfc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public beb N;
    public l7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public b61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public u49 e0;
    public String f;
    public boolean h;
    public vl4 n;
    public boolean r;
    public c1a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final lx2 J = new lx2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final u29 V = new u29(this, (byte) 1);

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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(k63.h).withEndAction(new r88((byte) 26, view, z)).start();
    }

    public static boolean e0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !mhc.z(user) && !mhc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String l0(String str) {
        Uri n1 = ywc.n1(str);
        if ("ton".equalsIgnoreCase(n1.getScheme())) {
            if ("transfer".equalsIgnoreCase(n1.getAuthority()) && n1.getPathSegments().size() == 1) {
                String str2 = n1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!ywc.x0(n1)) {
            return null;
        } else {
            String o1 = ywc.o1(n1);
            if (o1 != null) {
                return "@".concat(o1);
            }
            String queryParameter = n1.getQueryParameter("to");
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
    public final void Z(ArrayList arrayList, lfc lfcVar) {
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
            arrayList.add(cec.E(pl.M(4.0f)));
            lfcVar.V();
            arrayList.add(cec.v(qf6.M0(2131742655, null)));
            beb bebVar = this.N;
            cec cecVar = new cec(-1);
            cecVar.c = bebVar;
            cecVar.A = 50;
            arrayList.add(cecVar);
            lfcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(wtb.f0(getThemedColor(wtb.i6), 2, -1));
                    boolean z = qf6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = wtb.K(pl.M(46.0f), getThemedColor(wtb.Fi));
                    this.Y = K;
                    imageView.setImageDrawable(new qo2(K, getParentActivity().getResources().getDrawable(2131231836).mutate()));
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
                    frameLayout.addView(imageView, sye.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    en4.u(16.0f, 2131742733, 1, textView, null);
                    uub.X(textView, wtb.G6, getResourceProvider());
                    textView.setTypeface(pl.o());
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
                    frameLayout.addView(textView, sye.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    uub.X(this.I, wtb.y6, getResourceProvider());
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
                    frameLayout.addView(textView3, sye.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new n0d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = qf6.M0(2131742733, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(cec.E(pl.M(12.0f)));
                lfcVar.V();
                FrameLayout frameLayout2 = this.H;
                cec cecVar2 = new cec(-1);
                cecVar2.c = frameLayout2;
                cecVar2.A = 60;
                arrayList.add(cecVar2);
                lfcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = iw6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (e0(X1) && hashSet.add(Long.valueOf(X1.id))) {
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
                    arrayList.add(cec.E(pl.M(f)));
                    lfcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(cec.v(qf6.M0(2131746084, null)));
                    }
                }
                cec x = cec.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = pl.s0(user2.first_name, user2.last_name, trim);
                    String p = mhc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = pl.s0(a10.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new cr7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(cec.E(pl.M(f)));
                    lfcVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(cec.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                lfcVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(f32.i(qf6.a0(null, null, 2131742640, lowerCase), qf6.M0(2131745514, null)));
            }
        }
    }

    @Override
    public final CharSequence a0() {
        int i;
        if (this.e == null) {
            i = 2131742635;
        } else {
            i = 2131742536;
        }
        return qf6.M0(i, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            pj7.a0(i).a.b(new ym0(i, user.id, (byte) 2));
            pl.v1(this.O);
            m0(null, user);
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, pl.M(68.0f));
        this.a.setClipToPadding(false);
        wa waVar = this.a;
        waVar.g3.r = false;
        waVar.j(new q6b(this, (byte) 13));
        beb bebVar = new beb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.O = l7Var;
        uub.X(l7Var, wtb.G6, getResourceProvider());
        l7 l7Var2 = this.O;
        qub K = uub.K(0.72f, wtb.H6);
        uub.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(qf6.M0(2131742832, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        bebVar.addView(this.O, sye.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(qf6.M0(2131742670, null));
        TextView textView2 = this.P;
        int i = wtb.n6;
        uub.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(pl.o());
        this.P.setGravity(17);
        int p1 = wtb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = pl.M(16.0f);
        int p12 = wtb.p1(0.18f, getThemedColor(i));
        uub.R(textView3, wtb.i0(M, M, M, M, p1, p12, p12), uub.K(0.1f, i), uub.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new n0d(this, (byte) 2));
        d5f.b(this.P, 0.04f, 1.2f);
        bebVar.addView(this.P, sye.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new ql6(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232698);
        uub.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        uub.R(this.Q, wtb.f0(wtb.p1(0.12f, getThemedColor(i)), 1, -1), null, uub.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(qf6.M0(2131742642, null));
        this.Q.setOnClickListener(new n0d(this, (byte) 3));
        bebVar.addView(this.Q, sye.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = bebVar;
        c1a c1aVar = new c1a(true);
        this.x = c1aVar;
        c1aVar.a = new v59(this, (byte) 19);
        getNotificationCenter().b(this.J, es7.S0);
        iw6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        pj7.a0(i2).a.b(new ot(i2, 0, new q0d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(pl.M(14.0f), pl.M(10.0f), pl.M(14.0f), pl.M(10.0f));
        int themedColor = getThemedColor(wtb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, themedColor), themedColor, themedColor}));
        b61 b61Var = new b61(getResourceProvider(), context, true);
        b61Var.setRoundRadius(24);
        this.a0 = b61Var;
        b61Var.setText(qf6.M0(2131742789, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new n0d(this, (byte) 1));
        b61 b61Var2 = this.a0;
        if (b61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            b61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, sye.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, sye.e(-1, 68, 87));
        o0();
        this.a.g3.O(false);
        return this.fragmentView;
    }

    public final void f0(String str) {
        String l0 = l0(str);
        if (!this.isFinished && this.O != null && l0 != null) {
            if (l0.startsWith("@")) {
                int i = this.currentAccount;
                ah7.s1(i).a2().a(l0.substring(1), null, new hr0(i, new o0d(this, (byte) 1), (byte) 6));
                return;
            }
            this.O.setText(l0);
            l7 l7Var = this.O;
            l7Var.setSelection(l7Var.length());
            pl.v1(this.O);
            m0(l0, null);
        }
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        hr0 hr0Var = new hr0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new qc((byte) 0), new hg2(str, hr0Var, (byte) 21), ah7.s1(i2).u3, 0);
    }

    public final void h0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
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
            ywc.L0(getParentActivity(), this.currentAccount, wallettransaction, new ex1(this, cVar, user, str, (byte) 2), new aab(this, (byte) 14), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        c41 b0 = c41.b0(this);
        if (str2 == null) {
            str2 = qf6.M0(2131742807, null);
        }
        b0.f0(str2, false);
    }

    public final void i0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            pl.v1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = u49.k(this, this.Q, new sb((byte) 15), new o0d(this, (byte) 0), new p0d(this, (byte) 0));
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
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                    if (e0(X1) && (((r = mhc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = mhc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
                    if (e0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            wa waVar = this.a;
            if (waVar != null) {
                waVar.g3.O(true);
                return;
            }
            return;
        }
        wa waVar2 = this.a;
        if (waVar2 != null) {
            waVar2.g3.O(true);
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
            p0(z);
        }
    }

    public final void m0(String str, TLRPC.User user) {
        String str2;
        k0d k0dVar;
        if (this.e == null) {
            if (user != null) {
                k0dVar = new k0d(user);
            } else {
                k0d k0dVar2 = new k0d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                k0dVar2.A0(str2);
                k0dVar = k0dVar2;
            }
            presentFragment(k0dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            cr7 cr7Var = new cr7(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new ne7(this, cr7Var, (byte) 20));
            } else {
                cr7Var.a(str);
            }
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void o0() {
        int max = Math.max(0, this.c0 - this.b0);
        wa waVar = this.a;
        if (waVar != null) {
            waVar.setPadding(0, 0, 0, pl.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(pl.M(14.0f), pl.M(10.0f), pl.M(14.0f), pl.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = pl.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(k63.h).start();
                this.d0 = max;
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        u49 u49Var = this.e0;
        if (u49Var != null) {
            if (z) {
                u49Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        u49 u49Var = this.e0;
        if (u49Var != null) {
            u49Var.g();
            pl.D2(this.e0);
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
        getNotificationCenter().n(this.J, es7.S0);
        Runnable runnable = this.L;
        if (runnable != null) {
            pl.r(runnable);
        }
        vl4 vl4Var = this.n;
        if (vl4Var != null) {
            vl4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        o0();
    }

    @Override
    public final d9d onInsetsInternal(View view, d9d d9dVar) {
        this.c0 = d9dVar.a.f(8).d;
        return super.onInsetsInternal(view, d9dVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        u49 u49Var = this.e0;
        if (u49Var != null) {
            u49Var.g();
            pl.D2(this.e0);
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
            alertDialog$Builder.a.U = pl.U2(qf6.M0(2131746217, null));
            alertDialog$Builder.j(qf6.M0(2131747014, null), new q0d(this));
            alertDialog$Builder.g(qf6.M0(2131751729, null), null);
            int i2 = wtb.L5;
            alertDialog$Builder.l(2131624119, 72, wtb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            u29 u29Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(u29Var);
            this.U.addPrimaryClipChangedListener(u29Var);
        }
        k0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(wtb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{wtb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                wtb.A1(getThemedColor(wtb.Fi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void p0(boolean z) {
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
            int M = pl.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
