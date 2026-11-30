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
public final class hxc extends ecc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public wab N;
    public l7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public d51 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public q19 e0;
    public String f;
    public boolean h;
    public lm4 n;
    public boolean r;
    public cy9 x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final wv2 J = new wv2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final qz8 V = new qz8(this, (byte) 1);

    public static void b0(View view, boolean z, boolean z2) {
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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(t43.h).withEndAction(new q58((byte) 29, view, z)).start();
    }

    public static boolean c0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !cec.z(user) && !cec.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String j0(String str) {
        Uri g1 = otc.g1(str);
        if ("ton".equalsIgnoreCase(g1.getScheme())) {
            if ("transfer".equalsIgnoreCase(g1.getAuthority()) && g1.getPathSegments().size() == 1) {
                String str2 = g1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!otc.w0(g1)) {
            return null;
        } else {
            String h1 = otc.h1(g1);
            if (h1 != null) {
                return "@".concat(h1);
            }
            String queryParameter = g1.getQueryParameter("to");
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
    public final void X(ArrayList arrayList, ccc cccVar) {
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
            arrayList.add(tac.D(gl.M(4.0f)));
            cccVar.V();
            arrayList.add(tac.u(sc6.M0(2131742663, null)));
            wab wabVar = this.N;
            tac tacVar = new tac(-1);
            tacVar.c = wabVar;
            tacVar.A = 50;
            arrayList.add(tacVar);
            cccVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            int i4 = 0;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(pqb.f0(getThemedColor(pqb.i6), 2, -1));
                    boolean z = sc6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = pqb.K(gl.M(46.0f), getThemedColor(pqb.Fi));
                    this.Y = K;
                    imageView.setImageDrawable(new in2(K, getParentActivity().getResources().getDrawable(2131231836).mutate()));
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
                    frameLayout.addView(imageView, que.d(46, 46.0f, i5, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    me4.u(16.0f, 2131742741, 1, textView, null);
                    nrb.X(textView, pqb.G6, getResourceProvider());
                    textView.setTypeface(gl.o());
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
                    frameLayout.addView(textView, que.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    nrb.X(this.I, pqb.y6, getResourceProvider());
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
                    frameLayout.addView(textView3, que.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new cxc(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = sc6.M0(2131742741, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(tac.D(gl.M(12.0f)));
                cccVar.V();
                FrameLayout frameLayout2 = this.H;
                tac tacVar2 = new tac(-1);
                tacVar2.c = frameLayout2;
                tacVar2.A = 60;
                arrayList.add(tacVar2);
                cccVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = ot6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList3.get(i6);
                    i6++;
                    float f9 = f8;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (c0(X1) && hashSet.add(Long.valueOf(X1.id))) {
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
                    arrayList.add(tac.D(gl.M(f)));
                    cccVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        dp1.o(2131746089, null, arrayList);
                    }
                }
                tac w = tac.w(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    w.m = gl.s0(user2.first_name, user2.last_name, trim);
                    String p = cec.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        w.n = gl.s0(b00.i("@", p), null, "@".concat(trim));
                    }
                    i2 = i4;
                    w.G = new uu7(user2, w.m, w.n, (byte) 17);
                } else {
                    i2 = i4;
                }
                arrayList.add(w);
                i8++;
                i4 = i2;
            }
            int i10 = i4;
            if (this.M) {
                if (i8 == 0) {
                    arrayList.add(tac.D(gl.M(f)));
                    cccVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i11 = i10; i11 < i; i11++) {
                    arrayList.add(tac.q((-1) - i11, 18));
                }
            }
            if (i8 > 0 || this.M) {
                cccVar.U();
            }
            if (!this.M && i8 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                String M0 = sc6.M0(2131745521, null);
                Object[] objArr = new Object[1];
                objArr[i10] = lowerCase;
                arrayList.add(a22.i(sc6.a0(null, null, 2131742648, objArr), M0));
            }
        }
    }

    @Override
    public final CharSequence Y() {
        int i;
        if (this.e == null) {
            i = 2131742643;
        } else {
            i = 2131742603;
        }
        return sc6.M0(i, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            rg7.a0(i).a.c(new am0(i, user.id, (byte) 2));
            gl.u1(this.O);
            k0(null, user);
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.u1();
        this.a.setPadding(0, 0, 0, gl.M(68.0f));
        this.a.setClipToPadding(false);
        va vaVar = this.a;
        vaVar.g3.r = false;
        vaVar.j(new v6b(this, (byte) 12));
        wab wabVar = new wab((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.O = l7Var;
        nrb.X(l7Var, pqb.G6, getResourceProvider());
        l7 l7Var2 = this.O;
        jrb K = nrb.K(0.72f, pqb.H6);
        nrb.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(sc6.M0(2131742840, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        wabVar.addView(this.O, que.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(sc6.M0(2131742678, null));
        TextView textView2 = this.P;
        int i = pqb.n6;
        nrb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(gl.o());
        this.P.setGravity(17);
        int p1 = pqb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = gl.M(16.0f);
        int p12 = pqb.p1(0.18f, getThemedColor(i));
        nrb.R(textView3, pqb.i0(M, M, M, M, p1, p12, p12), nrb.K(0.1f, i), nrb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new cxc(this, (byte) 2));
        g1f.b(this.P, 0.04f, 1.2f);
        wabVar.addView(this.P, que.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new si6(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232697);
        nrb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        nrb.R(this.Q, pqb.f0(pqb.p1(0.12f, getThemedColor(i)), 1, -1), null, nrb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(sc6.M0(2131742650, null));
        this.Q.setOnClickListener(new cxc(this, (byte) 3));
        wabVar.addView(this.Q, que.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        i0(false);
        this.N = wabVar;
        cy9 cy9Var = new cy9(true);
        this.x = cy9Var;
        cy9Var.a = new t29(this, (byte) 19);
        getNotificationCenter().b(this.J, ep7.S0);
        ot6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        rg7.a0(i2).a.c(new at(i2, 0, new fxc(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(gl.M(14.0f), gl.M(10.0f), gl.M(14.0f), gl.M(10.0f));
        int themedColor = getThemedColor(pqb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, themedColor), themedColor, themedColor}));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        d51Var.setRoundRadius(24);
        this.a0 = d51Var;
        d51Var.setText(sc6.M0(2131742797, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new cxc(this, (byte) 1));
        d51 d51Var2 = this.a0;
        if (d51Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            d51Var2.setEnabled(z);
        }
        this.W.addView(this.a0, que.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, que.e(-1, 68, 87));
        m0();
        this.a.g3.O(false);
        return this.fragmentView;
    }

    public final void d0(String str) {
        String j0 = j0(str);
        if (!this.isFinished && this.O != null && j0 != null) {
            if (j0.startsWith("@")) {
                int i = this.currentAccount;
                ce7.s1(i).a2().a(j0.substring(1), null, new jq0(i, new dxc(this, (byte) 1), (byte) 6));
                return;
            }
            this.O.setText(j0);
            l7 l7Var = this.O;
            l7Var.setSelection(l7Var.length());
            gl.u1(this.O);
            k0(j0, null);
        }
    }

    public final void e0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        jq0 jq0Var = new jq0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new hc((byte) 0), new ze2(str, jq0Var, (byte) 21), ce7.s1(i2).s3, 0);
    }

    public final void f0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.x())) {
            if (user != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = user.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            otc.H0(getParentActivity(), this.currentAccount, wallettransaction, new ew1(this, cVar, user, str, (byte) 2), new bbb(this, (byte) 13), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        e31 b0 = e31.b0(this);
        if (str2 == null) {
            str2 = sc6.M0(2131742815, null);
        }
        b0.f0(str2, false);
    }

    public final void g0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            gl.u1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = q19.k(this, this.Q, new rb((byte) 15), new dxc(this, (byte) 0), new exc(this, (byte) 0));
            }
        }
    }

    public final void h0(String str) {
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
                    if (c0(X1) && (((r = cec.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = cec.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
                    if (c0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            va vaVar = this.a;
            if (vaVar != null) {
                vaVar.g3.O(true);
                return;
            }
            return;
        }
        va vaVar2 = this.a;
        if (vaVar2 != null) {
            vaVar2.g3.O(true);
        }
    }

    public final void i0(boolean z) {
        if (!this.r && this.O != null && this.Q != null) {
            ClipboardManager clipboardManager = this.U;
            if (clipboardManager != null) {
                this.T = clipboardManager.hasPrimaryClip();
            } else {
                this.T = false;
            }
            n0(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(String str, TLRPC.User user) {
        String str2;
        zwc zwcVar;
        if (this.e == null) {
            if (user != null) {
                zwcVar = new zwc(user);
            } else {
                zwc zwcVar2 = new zwc(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                zwcVar2.z0(str2);
                zwcVar = zwcVar2;
            }
            presentFragment(zwcVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c C = c.C(this.currentAccount);
            uu7 uu7Var = new uu7(this, C, user, (byte) 16);
            if (user != null) {
                C.k0(user, new qb7(this, uu7Var, (byte) 19));
            } else {
                uu7Var.a(str);
            }
        }
    }

    public final void l0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.C(this.currentAccount).x();
    }

    public final void m0() {
        int max = Math.max(0, this.c0 - this.b0);
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.setPadding(0, 0, 0, gl.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(gl.M(14.0f), gl.M(10.0f), gl.M(14.0f), gl.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = gl.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(t43.h).start();
                this.d0 = max;
            }
        }
    }

    public final void n0(boolean z) {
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
                b0(this.P, z3, z);
            }
            if (this.S != z2 || !z) {
                this.S = z2;
                b0(this.Q, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
            if (this.R) {
                f = 128.0f;
            } else if (this.S) {
                f = 60.0f;
            } else {
                f = 8.0f;
            }
            int M = gl.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q19 q19Var = this.e0;
        if (q19Var != null) {
            if (z) {
                q19Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        q19 q19Var = this.e0;
        if (q19Var != null) {
            q19Var.g();
            gl.C2(this.e0);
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
        getNotificationCenter().n(this.J, ep7.S0);
        Runnable runnable = this.L;
        if (runnable != null) {
            gl.r(runnable);
        }
        lm4 lm4Var = this.n;
        if (lm4Var != null) {
            lm4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        m0();
    }

    @Override
    public final i5d onInsetsInternal(View view, i5d i5dVar) {
        this.c0 = i5dVar.a.f(8).d;
        return super.onInsetsInternal(view, i5dVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        q19 q19Var = this.e0;
        if (q19Var != null) {
            q19Var.g();
            gl.C2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                g0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = gl.T2(sc6.M0(2131746222, null));
            alertDialog$Builder.j(sc6.M0(2131747019, null), new fxc(this));
            alertDialog$Builder.g(sc6.M0(2131751729, null), null);
            int i2 = pqb.L5;
            alertDialog$Builder.l(2131624119, 72, pqb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            qz8 qz8Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(qz8Var);
            this.U.addPrimaryClipChangedListener(qz8Var);
        }
        i0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(pqb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{pqb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                pqb.A1(getThemedColor(pqb.Fi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
