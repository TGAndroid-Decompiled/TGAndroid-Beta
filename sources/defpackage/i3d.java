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
public final class i3d extends dic {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public rcb N;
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
    public s79 e0;
    public String f;
    public boolean h;
    public k75 n;
    public boolean r;
    public p3a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ux2 J = new ux2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final v59 V = new v59(this, (byte) 1);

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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(t63.h).withEndAction(new lb8((byte) 26, view, z)).start();
    }

    public static boolean e0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !bkc.z(user) && !bkc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String l0(String str) {
        Uri n1 = ozc.n1(str);
        if ("ton".equalsIgnoreCase(n1.getScheme())) {
            if ("transfer".equalsIgnoreCase(n1.getAuthority()) && n1.getPathSegments().size() == 1) {
                String str2 = n1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!ozc.x0(n1)) {
            return null;
        } else {
            String o1 = ozc.o1(n1);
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
    public final void Z(ArrayList arrayList, bic bicVar) {
        float f;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.N != null) {
            arrayList.add(sgc.E(bm.M(4.0f)));
            bicVar.V();
            arrayList.add(sgc.v(kh6.M0(2131742604, null)));
            rcb rcbVar = this.N;
            sgc sgcVar = new sgc(-1);
            sgcVar.c = rcbVar;
            sgcVar.A = 50;
            arrayList.add(sgcVar);
            bicVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            int i4 = 0;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(nwb.f0(getThemedColor(nwb.i6), 2, -1));
                    boolean z = kh6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = nwb.K(bm.M(46.0f), getThemedColor(nwb.Di));
                    this.Y = K;
                    imageView.setImageDrawable(new zo2(K, getParentActivity().getResources().getDrawable(2131231837).mutate()));
                    int i5 = i3 | 16;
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
                    frameLayout.addView(imageView, k1f.d(46, 46.0f, i5, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    bh4.u(16.0f, 2131742682, 1, textView, null);
                    lxb.X(textView, nwb.G6, getResourceProvider());
                    textView.setTypeface(bm.o());
                    textView.setSingleLine();
                    textView.setGravity(i3);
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
                    frameLayout.addView(textView, k1f.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    lxb.X(this.I, nwb.y6, getResourceProvider());
                    this.I.setSingleLine();
                    this.I.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.I.setGravity(i3);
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
                    frameLayout.addView(textView3, k1f.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new d3d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = kh6.M0(2131742682, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(sgc.E(bm.M(12.0f)));
                bicVar.V();
                FrameLayout frameLayout2 = this.H;
                sgc sgcVar2 = new sgc(-1);
                sgcVar2.c = frameLayout2;
                sgcVar2.A = 60;
                arrayList.add(sgcVar2);
                bicVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = dy6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList3.get(i6);
                    i6++;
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
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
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
            int i8 = 0;
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                TLRPC.User user2 = (TLRPC.User) obj3;
                if (i8 == 0) {
                    arrayList.add(sgc.E(bm.M(f)));
                    bicVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(sgc.v(kh6.M0(2131746036, null)));
                    }
                }
                sgc x = sgc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = bm.s0(user2.first_name, user2.last_name, trim);
                    String p = bkc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = bm.s0(k10.i("@", p), null, "@".concat(trim));
                    }
                    i2 = i4;
                    x.G = new cg7(user2, x.m, x.n, (byte) 19);
                } else {
                    i2 = i4;
                }
                arrayList.add(x);
                i8++;
                i4 = i2;
            }
            int i10 = i4;
            if (this.M) {
                if (i8 == 0) {
                    arrayList.add(sgc.E(bm.M(f)));
                    bicVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i11 = i10; i11 < i; i11++) {
                    arrayList.add(sgc.q((-1) - i11, 18));
                }
            }
            if (i8 > 0 || this.M) {
                bicVar.U();
            }
            if (!this.M && i8 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                String M0 = kh6.M0(2131745465, null);
                Object[] objArr = new Object[1];
                objArr[i10] = lowerCase;
                arrayList.add(n32.i(kh6.a0(null, null, 2131742589, objArr), M0));
            }
        }
    }

    @Override
    public final CharSequence a0() {
        int i;
        if (this.e == null) {
            i = 2131742584;
        } else {
            i = 2131742485;
        }
        return kh6.M0(i, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            ml7.a0(i).a.b(new in0(i, user.id, (byte) 2));
            bm.w1(this.O);
            m0(null, user);
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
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
        zaVar.j(new c7b(this, (byte) 15));
        rcb rcbVar = new rcb((byte) 10, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.O = n7Var;
        lxb.X(n7Var, nwb.G6, getResourceProvider());
        n7 n7Var2 = this.O;
        hxb K = lxb.K(0.72f, nwb.H6);
        lxb.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(kh6.M0(2131742781, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        rcbVar.addView(this.O, k1f.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(kh6.M0(2131742619, null));
        TextView textView2 = this.P;
        int i = nwb.n6;
        lxb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(bm.o());
        this.P.setGravity(17);
        int r1 = nwb.r1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = bm.M(16.0f);
        int r12 = nwb.r1(0.18f, getThemedColor(i));
        lxb.R(textView3, nwb.i0(M, M, M, M, r1, r12, r12), lxb.K(0.1f, i), lxb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new d3d(this, (byte) 2));
        w7f.b(this.P, 0.04f, 1.2f);
        rcbVar.addView(this.P, k1f.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new sl6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232704);
        lxb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        lxb.R(this.Q, nwb.f0(nwb.r1(0.12f, getThemedColor(i)), 1, -1), null, lxb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(kh6.M0(2131742591, null));
        this.Q.setOnClickListener(new d3d(this, (byte) 3));
        rcbVar.addView(this.Q, k1f.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = rcbVar;
        p3a p3aVar = new p3a(true);
        this.x = p3aVar;
        p3aVar.a = new n19(this, (byte) 22);
        getNotificationCenter().b(this.J, dv7.U0);
        dy6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        ml7.a0(i2).a.b(new zt(i2, 0, new g3d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(bm.M(14.0f), bm.M(10.0f), bm.M(14.0f), bm.M(10.0f));
        int themedColor = getThemedColor(nwb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, themedColor), themedColor, themedColor}));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.a0 = l61Var;
        l61Var.setText(kh6.M0(2131742738, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new d3d(this, (byte) 1));
        l61 l61Var2 = this.a0;
        if (l61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            l61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, k1f.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, k1f.e(-1, 68, 87));
        o0();
        this.a.h3.O(false);
        return this.fragmentView;
    }

    public final void f0(String str) {
        String l0 = l0(str);
        if (!this.isFinished && this.O != null && l0 != null) {
            if (l0.startsWith("@")) {
                int i = this.currentAccount;
                xi7.s1(i).a2().a(l0.substring(1), null, new rr0(i, new e3d(this, (byte) 1), (byte) 7));
                return;
            }
            this.O.setText(l0);
            n7 n7Var = this.O;
            n7Var.setSelection(n7Var.length());
            bm.w1(this.O);
            m0(l0, null);
        }
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        rr0 rr0Var = new rr0(this, i, (byte) 8);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new pg2(str, rr0Var, (byte) 21), xi7.s1(i2).u3, 0);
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
            ozc.L0(getParentActivity(), this.currentAccount, wallettransaction, new mx1(this, cVar, user, str, (byte) 2), new u7b(this, (byte) 15), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        m41 b0 = m41.b0(this);
        if (str2 == null) {
            str2 = kh6.M0(2131742756, null);
        }
        b0.f0(str2, false);
    }

    public final void i0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            bm.w1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = s79.k(this, this.Q, new vb((byte) 15), new e3d(this, (byte) 0), new f3d(this, (byte) 0));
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
                    if (e0(X1) && (((r = bkc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = bkc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
        a3d a3dVar;
        if (this.e == null) {
            if (user != null) {
                a3dVar = new a3d(user);
            } else {
                a3d a3dVar2 = new a3d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                a3dVar2.A0(str2);
                a3dVar = a3dVar2;
            }
            presentFragment(a3dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            cg7 cg7Var = new cg7(this, D, user, (byte) 18);
            if (user != null) {
                D.n0(user, new lg7(this, cg7Var, (byte) 20));
            } else {
                cg7Var.a(str);
            }
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void o0() {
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
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(t63.h).start();
                this.d0 = max;
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        s79 s79Var = this.e0;
        if (s79Var != null) {
            if (z) {
                s79Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        s79 s79Var = this.e0;
        if (s79Var != null) {
            s79Var.g();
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
        getNotificationCenter().n(this.J, dv7.U0);
        Runnable runnable = this.L;
        if (runnable != null) {
            bm.r(runnable);
        }
        k75 k75Var = this.n;
        if (k75Var != null) {
            k75Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        o0();
    }

    @Override
    public final sbd onInsetsInternal(View view, sbd sbdVar) {
        this.c0 = sbdVar.a.f(8).d;
        return super.onInsetsInternal(view, sbdVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        s79 s79Var = this.e0;
        if (s79Var != null) {
            s79Var.g();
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
                i0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.V2(kh6.M0(2131746169, null));
            alertDialog$Builder.j(kh6.M0(2131746966, null), new g3d(this));
            alertDialog$Builder.g(kh6.M0(2131751730, null), null);
            int i2 = nwb.L5;
            alertDialog$Builder.l(2131624120, 72, nwb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            v59 v59Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(v59Var);
            this.U.addPrimaryClipChangedListener(v59Var);
        }
        k0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(nwb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{nwb.r1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                nwb.C1(getThemedColor(nwb.Di), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
            int M = bm.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
