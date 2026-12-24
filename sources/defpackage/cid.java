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
public final class cid extends uuc {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public gsb Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public f81 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public eh9 h0;
    public rb5 n;
    public boolean r;
    public wda x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final l03 M = new l03(this, (byte) 6);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final cf9 Y = new cf9(this, (byte) 1);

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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(m93.h).withEndAction(new ad8((byte) 26, view, z)).start();
    }

    public static boolean l0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !uwc.z(user) && !uwc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String s0(String str) {
        Uri v1 = ied.v1(str);
        if ("ton".equalsIgnoreCase(v1.getScheme())) {
            if ("transfer".equalsIgnoreCase(v1.getAuthority()) && v1.getPathSegments().size() == 1) {
                String str2 = v1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!ied.F0(v1)) {
            return null;
        } else {
            String w1 = ied.w1(v1);
            if (w1 != null) {
                return "@".concat(w1);
            }
            String queryParameter = v1.getQueryParameter("to");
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
        zaVar.l(new ucb(this, (byte) 18));
        gsb gsbVar = new gsb((byte) 9, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        n9c.X(n7Var, l8c.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        j9c K = n9c.K(0.72f, l8c.B6);
        n9c.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(xo6.M0(2131742638, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        gsbVar.addView(this.R, mgf.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(xo6.M0(2131742475, null));
        TextView textView2 = this.S;
        int i = l8c.h6;
        n9c.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(cn.o());
        this.S.setGravity(17);
        int q1 = l8c.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = cn.M(16.0f);
        int q12 = l8c.q1(0.18f, getThemedColor(i));
        n9c.R(textView3, l8c.h0(M, M, M, M, q1, q12, q12), n9c.K(0.1f, i), n9c.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new whd(this, (byte) 2));
        anf.b(this.S, 0.04f, 1.2f);
        gsbVar.addView(this.S, mgf.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new bid(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(2131232709);
        n9c.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        n9c.R(this.T, l8c.d0(l8c.q1(0.12f, getThemedColor(i)), 1, -1), null, n9c.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(xo6.M0(2131742446, null));
        this.T.setOnClickListener(new whd(this, (byte) 3));
        gsbVar.addView(this.T, mgf.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r0(false);
        this.Q = gsbVar;
        wda wdaVar = new wda(true);
        this.x = wdaVar;
        wdaVar.a = new eg9(this, (byte) 25);
        getNotificationCenter().b(this.M, j38.U0);
        x57.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        et7.a0(i2).a.b(new cv(i2, 0, new zhd(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(cn.M(14.0f), cn.M(10.0f), cn.M(14.0f), cn.M(10.0f));
        int themedColor = getThemedColor(l8c.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, themedColor), themedColor, themedColor}));
        f81 f81Var = new f81(getResourceProvider(), context, true);
        f81Var.setRoundRadius(24);
        this.d0 = f81Var;
        f81Var.setText(xo6.M0(2131742594, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new whd(this, (byte) 1));
        f81 f81Var2 = this.d0;
        if (f81Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            f81Var2.setEnabled(z);
        }
        this.Z.addView(this.d0, mgf.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.Z, mgf.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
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
            arrayList.add(htc.F(cn.M(4.0f)));
            sucVar.V();
            arrayList.add(htc.v(xo6.M0(2131742459, null)));
            gsb gsbVar = this.Q;
            htc htcVar = new htc(-1);
            htcVar.c = gsbVar;
            htcVar.A = 50;
            arrayList.add(htcVar);
            sucVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(l8c.d0(getThemedColor(l8c.c6), 2, -1));
                    boolean z = xo6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = l8c.I(cn.M(46.0f), getThemedColor(l8c.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new sr2(I, getParentActivity().getResources().getDrawable(2131231842).mutate()));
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
                    frameLayout.addView(imageView, mgf.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    rl4.u(16.0f, 2131742538, 1, textView, null);
                    n9c.X(textView, l8c.A6, getResourceProvider());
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
                    frameLayout.addView(textView, mgf.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    n9c.X(this.L, l8c.s6, getResourceProvider());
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
                    frameLayout.addView(textView3, mgf.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new whd(this, (byte) 0));
                    this.K = frameLayout;
                }
                TextView textView4 = this.J;
                String str = this.H;
                if (str == null) {
                    str = xo6.M0(2131742538, null);
                }
                textView4.setText(str);
                this.L.setText(this.y);
                arrayList.add(htc.F(cn.M(12.0f)));
                sucVar.V();
                FrameLayout frameLayout2 = this.K;
                htc htcVar2 = new htc(-1);
                htcVar2.c = frameLayout2;
                htcVar2.A = 60;
                arrayList.add(htcVar2);
                sucVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = x57.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (l0(a2) && hashSet.add(Long.valueOf(a2.id))) {
                        arrayList2.add(a2);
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
                    arrayList.add(htc.F(cn.M(f)));
                    sucVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(htc.v(xo6.M0(2131745931, null)));
                    }
                }
                htc x = htc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = cn.s0(user2.first_name, user2.last_name, trim);
                    String p = uwc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = cn.s0(y50.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new n18(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.P) {
                if (i6 == 0) {
                    arrayList.add(htc.F(cn.M(f)));
                    sucVar.V();
                }
                if (this.H != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(htc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.P) {
                sucVar.U();
            }
            if (!this.P && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(i52.i(xo6.a0(null, null, 2131742444, lowerCase), xo6.M0(2131745360, null)));
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        int i;
        if (this.e == null) {
            i = 2131742439;
        } else {
            i = 2131742337;
        }
        return xo6.M0(i, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            et7.a0(i).a.b(new bp0(i, user.id, (byte) 2));
            cn.x1(this.R);
            t0(null, user);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final void m0(String str) {
        String s0 = s0(str);
        if (!this.isFinished && this.R != null && s0 != null) {
            if (s0.startsWith("@")) {
                int i = this.currentAccount;
                pq7.v1(i).d2().a(s0.substring(1), null, new it0(i, new xhd(this, (byte) 1), (byte) 6));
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
        it0 it0Var = new it0(this, i, (byte) 7);
        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/dns/records";
        tLMethod_toncenter_performApiRequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new ej2(str, it0Var, (byte) 22), pq7.v1(i2).x3, 0);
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
            ied.T0(getParentActivity(), this.currentAccount, wallettransaction, new fz1(this, cVar, user, str, (byte) 2), new zib(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        d61 b0 = d61.b0(this);
        if (str2 == null) {
            str2 = xo6.M0(2131742612, null);
        }
        b0.f0(str2, false);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        eh9 eh9Var = this.h0;
        if (eh9Var != null) {
            if (z) {
                eh9Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        eh9 eh9Var = this.h0;
        if (eh9Var != null) {
            eh9Var.g();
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
        getNotificationCenter().n(this.M, j38.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            cn.r(runnable);
        }
        rb5 rb5Var = this.n;
        if (rb5Var != null) {
            rb5Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override
    public final rqd onInsetsInternal(View view, rqd rqdVar) {
        this.f0 = rqdVar.a.f(8).d;
        return super.onInsetsInternal(view, rqdVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        eh9 eh9Var = this.h0;
        if (eh9Var != null) {
            eh9Var.g();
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
            alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746064, null));
            alertDialog$Builder.j(xo6.M0(2131746862, null), new zhd(this));
            alertDialog$Builder.g(xo6.M0(2131751695, null), null);
            int i2 = l8c.F5;
            alertDialog$Builder.l(2131624137, 72, l8c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            cf9 cf9Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(cf9Var);
            this.X.addPrimaryClipChangedListener(cf9Var);
        }
        r0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(l8c.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{l8c.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                l8c.B1(getThemedColor(l8c.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
                this.h0 = eh9.k(this, this.T, new vb((byte) 15), new xhd(this, (byte) 0), new yhd(this, (byte) 0));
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
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(dialog.id));
                    if (l0(a2) && (((r = uwc.r(a2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = uwc.p(a2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(a2.id))) {
                            arrayList.add(a2);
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
        thd thdVar;
        if (this.e == null) {
            if (user != null) {
                thdVar = new thd(user);
            } else {
                thd thdVar2 = new thd(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.H;
                } else {
                    str2 = null;
                }
                thdVar2.I0(str2);
                thdVar = thdVar2;
            }
            presentFragment(thdVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.d0.setLoading(true);
            c F = c.F(this.currentAccount);
            n18 n18Var = new n18(this, F, user, false, (byte) 21);
            if (user != null) {
                F.q0(user, new nn7(this, n18Var, (byte) 22));
            } else {
                n18Var.a(str);
            }
        }
    }

    public final void u0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.F(this.currentAccount).A();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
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
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(m93.h).start();
                this.g0 = max;
            }
        }
    }

    public final void x0(boolean z) {
        boolean z2;
        float f;
        if (this.T != null) {
            boolean z3 = false;
            if (this.R.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && this.W) {
                z3 = true;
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
                f = 128.0f;
            } else if (this.V) {
                f = 60.0f;
            } else {
                f = 8.0f;
            }
            int M = cn.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
