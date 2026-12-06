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
public final class m2d extends jhc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public zfb N;
    public n7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public g61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public m69 e0;
    public String f;
    public boolean h;
    public sk4 n;
    public boolean r;
    public u2a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final px2 J = new px2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final l49 V = new l49(this, (byte) 1);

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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(n63.h).withEndAction(new ga8((byte) 26, view, z)).start();
    }

    public static boolean e0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !ijc.z(user) && !ijc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String l0(String str) {
        Uri n1 = wyc.n1(str);
        if ("ton".equalsIgnoreCase(n1.getScheme())) {
            if ("transfer".equalsIgnoreCase(n1.getAuthority()) && n1.getPathSegments().size() == 1) {
                String str2 = n1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!wyc.x0(n1)) {
            return null;
        } else {
            String o1 = wyc.o1(n1);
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
    public final void Z(ArrayList arrayList, hhc hhcVar) {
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
            arrayList.add(yfc.E(ul.M(4.0f)));
            hhcVar.V();
            arrayList.add(yfc.v(fg6.M0(2131742613, null)));
            zfb zfbVar = this.N;
            yfc yfcVar = new yfc(-1);
            yfcVar.c = zfbVar;
            yfcVar.A = 50;
            arrayList.add(yfcVar);
            hhcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(svb.f0(getThemedColor(svb.i6), 2, -1));
                    boolean z = fg6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = svb.K(ul.M(46.0f), getThemedColor(svb.Di));
                    this.Y = K;
                    imageView.setImageDrawable(new uo2(K, getParentActivity().getResources().getDrawable(2131231836).mutate()));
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
                    frameLayout.addView(imageView, n0f.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    xg4.u(16.0f, 2131742691, 1, textView, null);
                    qwb.X(textView, svb.G6, getResourceProvider());
                    textView.setTypeface(ul.o());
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
                    frameLayout.addView(textView, n0f.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    qwb.X(this.I, svb.y6, getResourceProvider());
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
                    frameLayout.addView(textView3, n0f.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new h2d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = fg6.M0(2131742691, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(yfc.E(ul.M(12.0f)));
                hhcVar.V();
                FrameLayout frameLayout2 = this.H;
                yfc yfcVar2 = new yfc(-1);
                yfcVar2.c = frameLayout2;
                yfcVar2.A = 60;
                arrayList.add(yfcVar2);
                hhcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = yw6.d0(this.currentAccount).j1;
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
                    arrayList.add(yfc.E(ul.M(f)));
                    hhcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(yfc.v(fg6.M0(2131746045, null)));
                    }
                }
                yfc x = yfc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = ul.s0(user2.first_name, user2.last_name, trim);
                    String p = ijc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = ul.s0(f10.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new ds7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(yfc.E(ul.M(f)));
                    hhcVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(yfc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                hhcVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(j32.i(fg6.a0(null, null, 2131742598, lowerCase), fg6.M0(2131745474, null)));
            }
        }
    }

    @Override
    public final CharSequence a0() {
        int i;
        if (this.e == null) {
            i = 2131742593;
        } else {
            i = 2131742494;
        }
        return fg6.M0(i, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            gk7.a0(i).a.b(new dn0(i, user.id, (byte) 2));
            ul.v1(this.O);
            m0(null, user);
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, ul.M(68.0f));
        this.a.setClipToPadding(false);
        ya yaVar = this.a;
        yaVar.h3.r = false;
        yaVar.j(new y6b(this, (byte) 14));
        zfb zfbVar = new zfb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.O = n7Var;
        qwb.X(n7Var, svb.G6, getResourceProvider());
        n7 n7Var2 = this.O;
        mwb K = qwb.K(0.72f, svb.H6);
        qwb.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(fg6.M0(2131742790, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        zfbVar.addView(this.O, n0f.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(fg6.M0(2131742628, null));
        TextView textView2 = this.P;
        int i = svb.n6;
        qwb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(ul.o());
        this.P.setGravity(17);
        int r1 = svb.r1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = ul.M(16.0f);
        int r12 = svb.r1(0.18f, getThemedColor(i));
        qwb.R(textView3, svb.i0(M, M, M, M, r1, r12, r12), qwb.K(0.1f, i), qwb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new h2d(this, (byte) 2));
        b7f.b(this.P, 0.04f, 1.2f);
        zfbVar.addView(this.P, n0f.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new fm6(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232702);
        qwb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        qwb.R(this.Q, svb.f0(svb.r1(0.12f, getThemedColor(i)), 1, -1), null, qwb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(fg6.M0(2131742600, null));
        this.Q.setOnClickListener(new h2d(this, (byte) 3));
        zfbVar.addView(this.Q, n0f.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = zfbVar;
        u2a u2aVar = new u2a(true);
        this.x = u2aVar;
        u2aVar.a = new he9(this, (byte) 19);
        getNotificationCenter().b(this.J, yt7.U0);
        yw6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        gk7.a0(i2).a.b(new tt(i2, 0, new k2d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(ul.M(14.0f), ul.M(10.0f), ul.M(14.0f), ul.M(10.0f));
        int themedColor = getThemedColor(svb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, themedColor), themedColor, themedColor}));
        g61 g61Var = new g61(getResourceProvider(), context, true);
        g61Var.setRoundRadius(24);
        this.a0 = g61Var;
        g61Var.setText(fg6.M0(2131742747, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new h2d(this, (byte) 1));
        g61 g61Var2 = this.a0;
        if (g61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            g61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, n0f.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, n0f.e(-1, 68, 87));
        o0();
        this.a.h3.O(false);
        return this.fragmentView;
    }

    public final void f0(String str) {
        String l0 = l0(str);
        if (!this.isFinished && this.O != null && l0 != null) {
            if (l0.startsWith("@")) {
                int i = this.currentAccount;
                qh7.s1(i).a2().a(l0.substring(1), null, new mr0(i, new i2d(this, (byte) 1), (byte) 6));
                return;
            }
            this.O.setText(l0);
            n7 n7Var = this.O;
            n7Var.setSelection(n7Var.length());
            ul.v1(this.O);
            m0(l0, null);
        }
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        mr0 mr0Var = new mr0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new sc((byte) 0), new lg2(str, mr0Var, (byte) 21), qh7.s1(i2).u3, 0);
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
            wyc.L0(getParentActivity(), this.currentAccount, wallettransaction, new ix1(this, cVar, user, str, (byte) 2), new x6b(this, (byte) 15), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        h41 b0 = h41.b0(this);
        if (str2 == null) {
            str2 = fg6.M0(2131742765, null);
        }
        b0.f0(str2, false);
    }

    public final void i0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            ul.v1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = m69.k(this, this.Q, new ub((byte) 15), new i2d(this, (byte) 0), new j2d(this, (byte) 0));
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
                    if (e0(X1) && (((r = ijc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = ijc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
            ya yaVar = this.a;
            if (yaVar != null) {
                yaVar.h3.O(true);
                return;
            }
            return;
        }
        ya yaVar2 = this.a;
        if (yaVar2 != null) {
            yaVar2.h3.O(true);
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
        e2d e2dVar;
        if (this.e == null) {
            if (user != null) {
                e2dVar = new e2d(user);
            } else {
                e2d e2dVar2 = new e2d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                e2dVar2.A0(str2);
                e2dVar = e2dVar2;
            }
            presentFragment(e2dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            ds7 ds7Var = new ds7(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new ff7(this, ds7Var, (byte) 20));
            } else {
                ds7Var.a(str);
            }
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void o0() {
        int max = Math.max(0, this.c0 - this.b0);
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.setPadding(0, 0, 0, ul.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(ul.M(14.0f), ul.M(10.0f), ul.M(14.0f), ul.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = ul.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(n63.h).start();
                this.d0 = max;
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        m69 m69Var = this.e0;
        if (m69Var != null) {
            if (z) {
                m69Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        m69 m69Var = this.e0;
        if (m69Var != null) {
            m69Var.g();
            ul.D2(this.e0);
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
        getNotificationCenter().n(this.J, yt7.U0);
        Runnable runnable = this.L;
        if (runnable != null) {
            ul.r(runnable);
        }
        sk4 sk4Var = this.n;
        if (sk4Var != null) {
            sk4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        o0();
    }

    @Override
    public final zad onInsetsInternal(View view, zad zadVar) {
        this.c0 = zadVar.a.f(8).d;
        return super.onInsetsInternal(view, zadVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        m69 m69Var = this.e0;
        if (m69Var != null) {
            m69Var.g();
            ul.D2(this.e0);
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
            alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746178, null));
            alertDialog$Builder.j(fg6.M0(2131746975, null), new k2d(this));
            alertDialog$Builder.g(fg6.M0(2131751730, null), null);
            int i2 = svb.L5;
            alertDialog$Builder.l(2131624120, 72, svb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            l49 l49Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(l49Var);
            this.U.addPrimaryClipChangedListener(l49Var);
        }
        k0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(svb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{svb.r1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                svb.C1(getThemedColor(svb.Di), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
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
            int M = ul.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
