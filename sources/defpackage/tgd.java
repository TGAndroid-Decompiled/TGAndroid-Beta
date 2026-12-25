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
public final class tgd extends ltc {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public irb Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public d81 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public dg9 h0;
    public w85 n;
    public boolean r;
    public wca x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final j03 M = new j03(this, (byte) 6);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final de9 Y = new de9(this, (byte) 1);

    public static void k0(View view, boolean z, boolean z2) {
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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(k93.h).withEndAction(new mj8((byte) 25, view, z)).start();
    }

    public static boolean l0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !lvc.z(user) && !lvc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String s0(String str) {
        Uri y1 = ycd.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!ycd.F0(y1)) {
            return null;
        } else {
            String z1 = ycd.z1(y1);
            if (z1 != null) {
                return "@".concat(z1);
            }
            String queryParameter = y1.getQueryParameter("to");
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
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        boolean z = true;
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        zaVar.j3.r = false;
        zaVar.l(new wbb(this, (byte) 18));
        irb irbVar = new irb((byte) 9, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        f8c.X(n7Var, d7c.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        b8c K = f8c.K(0.72f, d7c.B6);
        f8c.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(uo6.M0(2131742641, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        irbVar.addView(this.R, eff.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(uo6.M0(2131742478, null));
        TextView textView2 = this.S;
        int i = d7c.h6;
        f8c.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(cn.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(cn.M(58.0f));
        this.S.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        int q1 = d7c.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = cn.M(16.0f);
        int q12 = d7c.q1(0.18f, getThemedColor(i));
        f8c.R(textView3, d7c.h0(M, M, M, M, q1, q12, q12), f8c.K(0.1f, i), f8c.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new ngd(this, (byte) 2));
        slf.b(this.S, 0.04f, 1.2f);
        irbVar.addView(this.S, eff.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new sgd(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(2131232709);
        f8c.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        f8c.R(this.T, d7c.d0(d7c.q1(0.12f, getThemedColor(i)), 1, -1), null, f8c.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(uo6.M0(2131742449, null));
        this.T.setOnClickListener(new ngd(this, (byte) 3));
        irbVar.addView(this.T, eff.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r0(false);
        this.Q = irbVar;
        wca wcaVar = new wca(true);
        this.x = wcaVar;
        wcaVar.a = new ef9(this, (byte) 25);
        getNotificationCenter().b(this.M, v28.U0);
        i57.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        qs7.a0(i2).a.b(new cv(i2, 0, new qgd(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(cn.M(14.0f), cn.M(10.0f), cn.M(14.0f), cn.M(10.0f));
        int themedColor = getThemedColor(d7c.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, themedColor), themedColor, themedColor}));
        d81 d81Var = new d81(getResourceProvider(), context, true);
        d81Var.setRoundRadius(24);
        this.d0 = d81Var;
        d81Var.setText(uo6.M0(2131742597, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new ngd(this, (byte) 1));
        d81 d81Var2 = this.d0;
        if (d81Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            d81Var2.setEnabled(z);
        }
        this.Z.addView(this.d0, eff.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.Z, eff.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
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
        if (this.Q != null) {
            arrayList.add(yrc.F(cn.M(4.0f)));
            jtcVar.V();
            arrayList.add(yrc.v(uo6.M0(2131742462, null)));
            irb irbVar = this.Q;
            yrc yrcVar = new yrc(-1);
            yrcVar.c = irbVar;
            yrcVar.A = 50;
            arrayList.add(yrcVar);
            jtcVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(d7c.d0(getThemedColor(d7c.c6), 2, -1));
                    boolean z = uo6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = d7c.I(cn.M(46.0f), getThemedColor(d7c.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new qr2(I, getParentActivity().getResources().getDrawable(2131231842).mutate()));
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
                    frameLayout.addView(imageView, eff.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    pl4.u(16.0f, 2131742541, 1, textView, null);
                    f8c.X(textView, d7c.A6, getResourceProvider());
                    textView.setTypeface(cn.o());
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
                    frameLayout.addView(textView, eff.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    f8c.X(this.L, d7c.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i2);
                    TextView textView3 = this.L;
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
                    frameLayout.addView(textView3, eff.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new ngd(this, (byte) 0));
                    this.K = frameLayout;
                }
                TextView textView4 = this.J;
                String str = this.H;
                if (str == null) {
                    str = uo6.M0(2131742541, null);
                }
                textView4.setText(str);
                this.L.setText(this.y);
                arrayList.add(yrc.F(cn.M(12.0f)));
                jtcVar.V();
                FrameLayout frameLayout2 = this.K;
                yrc yrcVar2 = new yrc(-1);
                yrcVar2.c = frameLayout2;
                yrcVar2.A = 60;
                arrayList.add(yrcVar2);
                jtcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = i57.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (l0(b2) && hashSet.add(Long.valueOf(b2.id))) {
                        arrayList2.add(b2);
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
                    arrayList.add(yrc.F(cn.M(f)));
                    jtcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(yrc.v(uo6.M0(2131745934, null)));
                    }
                }
                yrc x = yrc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = cn.s0(user2.first_name, user2.last_name, trim);
                    String p = lvc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = cn.s0(y50.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new z08(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.P) {
                if (i6 == 0) {
                    arrayList.add(yrc.F(cn.M(f)));
                    jtcVar.V();
                }
                if (this.H != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(yrc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.P) {
                jtcVar.U();
            }
            if (!this.P && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(g52.i(uo6.a0(null, null, 2131742447, lowerCase), uo6.M0(2131745363, null)));
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        int i;
        if (this.e == null) {
            i = 2131742442;
        } else {
            i = 2131742340;
        }
        return uo6.M0(i, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            qs7.a0(i).a.b(new ap0(i, user.id, (byte) 2));
            cn.x1(this.R);
            t0(null, user);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void m0(String str) {
        String s0 = s0(str);
        if (!this.isFinished && this.R != null && s0 != null) {
            if (s0.startsWith("@")) {
                int i = this.currentAccount;
                cq7.w1(i).e2().a(s0.substring(1), null, new ht0(i, new ogd(this, (byte) 1), (byte) 6));
                return;
            }
            this.R.setText(s0);
            n7 n7Var = this.R;
            n7Var.setSelection(n7Var.length());
            cn.x1(this.R);
            t0(s0, null);
        }
    }

    public final void n0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        ht0 ht0Var = new ht0(this, i, (byte) 7);
        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/dns/records";
        tLMethod_toncenter_performApiRequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new cj2(str, ht0Var, (byte) 22), cq7.w1(i2).x3, 0);
    }

    public final void o0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.A())) {
            if (user != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = user.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            ycd.V0(getParentActivity(), this.currentAccount, wallettransaction, new dz1(this, cVar, user, str, (byte) 2), new aib(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        b61 b0 = b61.b0(this);
        if (str2 == null) {
            str2 = uo6.M0(2131742615, null);
        }
        b0.f0(str2, false);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        dg9 dg9Var = this.h0;
        if (dg9Var != null) {
            if (z) {
                dg9Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        dg9 dg9Var = this.h0;
        if (dg9Var != null) {
            dg9Var.g();
            cn.F2(this.h0);
            this.h0 = null;
        }
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        TextView textView = this.S;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.M, v28.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            cn.r(runnable);
        }
        w85 w85Var = this.n;
        if (w85Var != null) {
            w85Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override
    public final ipd onInsetsInternal(View view, ipd ipdVar) {
        this.f0 = ipdVar.a.f(8).d;
        return super.onInsetsInternal(view, ipdVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        dg9 dg9Var = this.h0;
        if (dg9Var != null) {
            dg9Var.g();
            cn.F2(this.h0);
            this.h0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                p0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746067, null));
            alertDialog$Builder.j(uo6.M0(2131746865, null), new qgd(this));
            alertDialog$Builder.g(uo6.M0(2131751695, null), null);
            int i2 = d7c.F5;
            alertDialog$Builder.l(2131624137, 72, d7c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            de9 de9Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(de9Var);
            this.X.addPrimaryClipChangedListener(de9Var);
        }
        r0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(d7c.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{d7c.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                d7c.B1(getThemedColor(d7c.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cn.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        w0();
    }

    public final void p0() {
        if (getParentActivity() != null && this.h0 == null && this.T != null) {
            cn.x1(this.R);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.h0 = dg9.k(this, this.T, new vb((byte) 15), new ogd(this, (byte) 0), new pgd(this, (byte) 0));
            }
        }
    }

    public final void q0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (!TextUtils.isEmpty(str) && this.y == null && this.H == null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = getMessagesController().N;
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                if (dialog != null && dialog.id > 0) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(dialog.id));
                    if (l0(b2) && (((r = lvc.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = lvc.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(b2.id))) {
                            arrayList.add(b2);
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
                    if (l0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.j3.O(true);
        }
    }

    public final void r0(boolean z) {
        if (!this.r && this.R != null && this.T != null) {
            ClipboardManager clipboardManager = this.X;
            if (clipboardManager != null) {
                this.W = clipboardManager.hasPrimaryClip();
            } else {
                this.W = false;
            }
            x0(z);
        }
    }

    public final void t0(String str, TLRPC.User user) {
        String str2;
        kgd kgdVar;
        if (this.e == null) {
            if (user != null) {
                kgdVar = new kgd(user);
            } else {
                kgd kgdVar2 = new kgd(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.H;
                } else {
                    str2 = null;
                }
                kgdVar2.I0(str2);
                kgdVar = kgdVar2;
            }
            presentFragment(kgdVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.d0.setLoading(true);
            c F = c.F(this.currentAccount);
            z08 z08Var = new z08(this, F, user, false, (byte) 20);
            if (user != null) {
                F.q0(user, new ym7(this, z08Var, (byte) 22));
            } else {
                z08Var.a(str);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.F(this.currentAccount).A();
    }

    public final void w0() {
        int max = Math.max(0, this.f0 - this.e0);
        za zaVar = this.a;
        if (zaVar != null) {
            zi0.i(zaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), cn.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(cn.M(14.0f), cn.M(10.0f), cn.M(14.0f), cn.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = cn.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(k93.h).start();
                this.g0 = max;
            }
        }
    }

    public final void x0(boolean z) {
        boolean z2;
        float f;
        int M;
        if (this.T != null) {
            boolean z3 = true;
            if (this.R.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || !this.W) {
                z3 = false;
            }
            if (this.U != z3 || !z) {
                this.U = z3;
                k0(this.S, z3, z);
            }
            if (this.V != z2 || !z) {
                this.V = z2;
                k0(this.T, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            if (this.U) {
                this.S.measure(0, 0);
                M = this.S.getMeasuredWidth() + cn.M(70.0f);
            } else {
                if (this.V) {
                    f = 60.0f;
                } else {
                    f = 8.0f;
                }
                M = cn.M(f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
