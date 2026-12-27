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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class k1f extends yde {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public asb Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public z71 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public zg9 h0;
    public lb5 n;
    public boolean r;
    public oda x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final d03 M = new d03(this, (byte) 7);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final ze9 Y = new ze9(this, (byte) 1);

    public static void l0(View view, boolean z, boolean z2) {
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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(d93.h).withEndAction(new vc8((byte) 26, view, z)).start();
    }

    public static boolean m0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !zfe.z(user) && !zfe.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String t0(String str) {
        Uri y1 = pxe.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!pxe.F0(y1)) {
            return null;
        } else {
            String z1 = pxe.z1(y1);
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
        zaVar.l(new ncb(this, (byte) 18));
        asb asbVar = new asb((byte) 9, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        qsd.X(n7Var, ord.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        msd K = qsd.K(0.72f, ord.B6);
        qsd.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(qo6.M0(2131742641, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        asbVar.addView(this.R, tzg.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(qo6.M0(2131742478, null));
        TextView textView2 = this.S;
        int i = ord.h6;
        qsd.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(an.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(an.M(58.0f));
        this.S.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        int q1 = ord.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = an.M(16.0f);
        int q12 = ord.q1(0.18f, getThemedColor(i));
        qsd.R(textView3, ord.h0(M, M, M, M, q1, q12, q12), qsd.K(0.1f, i), qsd.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new f1f(this, (byte) 2));
        m6h.b(this.S, 0.04f, 1.2f);
        asbVar.addView(this.S, tzg.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new w0f(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(2131232709);
        qsd.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        qsd.R(this.T, ord.d0(ord.q1(0.12f, getThemedColor(i)), 1, -1), null, qsd.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(qo6.M0(2131742449, null));
        this.T.setOnClickListener(new f1f(this, (byte) 3));
        asbVar.addView(this.T, tzg.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s0(false);
        this.Q = asbVar;
        oda odaVar = new oda(true);
        this.x = odaVar;
        odaVar.a = new tee(this, (byte) 1);
        getNotificationCenter().b(this.M, e38.U0);
        q57.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        at7.b0(i2).a.b(new av(i2, 0, new i1f(this), (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(an.M(14.0f), an.M(10.0f), an.M(14.0f), an.M(10.0f));
        int themedColor = getThemedColor(ord.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, themedColor), themedColor, themedColor}));
        z71 z71Var = new z71(getResourceProvider(), context, true);
        z71Var.setRoundRadius(24);
        this.d0 = z71Var;
        z71Var.setText(qo6.M0(2131742597, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new f1f(this, (byte) 1));
        z71 z71Var2 = this.d0;
        if (z71Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            z71Var2.setEnabled(z);
        }
        this.Z.addView(this.d0, tzg.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.Z, tzg.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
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
        if (this.Q != null) {
            arrayList.add(lce.F(an.M(4.0f)));
            wdeVar.V();
            arrayList.add(lce.v(qo6.M0(2131742462, null)));
            asb asbVar = this.Q;
            lce lceVar = new lce(-1);
            lceVar.c = asbVar;
            lceVar.A = 50;
            arrayList.add(lceVar);
            wdeVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            int i4 = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(ord.d0(getThemedColor(ord.c6), 2, -1));
                    boolean z = qo6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = ord.I(an.M(46.0f), getThemedColor(ord.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new kr2(I, getParentActivity().getResources().getDrawable(2131231842).mutate()));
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
                    frameLayout.addView(imageView, tzg.d(46, 46.0f, i5, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    kl4.u(16.0f, 2131742541, 1, textView, null);
                    qsd.X(textView, ord.A6, getResourceProvider());
                    textView.setTypeface(an.o());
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
                    frameLayout.addView(textView, tzg.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(this.L, ord.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i3);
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
                    frameLayout.addView(textView3, tzg.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new f1f(this, (byte) 0));
                    this.K = frameLayout;
                }
                TextView textView4 = this.J;
                String str = this.H;
                if (str == null) {
                    str = qo6.M0(2131742541, null);
                }
                textView4.setText(str);
                this.L.setText(this.y);
                arrayList.add(lce.F(an.M(12.0f)));
                wdeVar.V();
                FrameLayout frameLayout2 = this.K;
                lce lceVar2 = new lce(-1);
                lceVar2.c = frameLayout2;
                lceVar2.A = 60;
                arrayList.add(lceVar2);
                wdeVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = q57.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList3.get(i6);
                    i6++;
                    float f9 = f8;
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(((t9c) obj).peer.user_id));
                    if (m0(b2) && hashSet.add(Long.valueOf(b2.id))) {
                        arrayList2.add(b2);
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
                    arrayList.add(lce.F(an.M(f)));
                    wdeVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(lce.v(qo6.M0(2131745934, null)));
                    }
                }
                lce x = lce.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = an.s0(user2.first_name, user2.last_name, trim);
                    String p = zfe.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = an.s0(w50.i("@", p), null, "@".concat(trim));
                    }
                    i2 = i4;
                    x.G = new mn7(user2, x.m, x.n, (byte) 22);
                } else {
                    i2 = i4;
                }
                arrayList.add(x);
                i8++;
                i4 = i2;
            }
            int i10 = i4;
            if (this.P) {
                if (i8 == 0) {
                    arrayList.add(lce.F(an.M(f)));
                    wdeVar.V();
                }
                if (this.H != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i11 = i10; i11 < i; i11++) {
                    arrayList.add(lce.q((-1) - i11, 18));
                }
            }
            if (i8 > 0 || this.P) {
                wdeVar.U();
            }
            if (!this.P && i8 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                String M0 = qo6.M0(2131745363, null);
                Object[] objArr = new Object[1];
                objArr[i10] = lowerCase;
                arrayList.add(b52.i(qo6.a0(null, null, 2131742447, objArr), M0));
            }
        }
    }

    @Override
    public final CharSequence i0() {
        int i;
        if (this.e == null) {
            i = 2131742442;
        } else {
            i = 2131742340;
        }
        return qo6.M0(i, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            at7.b0(i).a.b(new xo0(i, user.id, (byte) 2));
            an.x1(this.R);
            u0(null, user);
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void n0(String str) {
        String t0 = t0(str);
        if (!this.isFinished && this.R != null && t0 != null) {
            if (t0.startsWith("@")) {
                int i = this.currentAccount;
                kq7.w1(i).e2().a(t0.substring(1), null, new dt0(i, new g1f(this, (byte) 1), (byte) 6));
                return;
            }
            this.R.setText(t0);
            n7 n7Var = this.R;
            n7Var.setSelection(n7Var.length());
            an.x1(this.R);
            u0(t0, null);
        }
    }

    public final void o0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        dt0 dt0Var = new dt0(this, i, (byte) 7);
        ?? tLMethod = new TLMethod();
        tLMethod.endpoint = "/api/v3/dns/records";
        tLMethod.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new vi2(str, dt0Var, (byte) 22), kq7.w1(i2).x3, 0);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zg9 zg9Var = this.h0;
        if (zg9Var != null) {
            if (z) {
                zg9Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        zg9 zg9Var = this.h0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.h0);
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
        getNotificationCenter().n(this.M, e38.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            an.r(runnable);
        }
        lb5 lb5Var = this.n;
        if (lb5Var != null) {
            lb5Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        this.f0 = w9fVar.a.f(8).d;
        return super.onInsetsInternal(view, w9fVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        zg9 zg9Var = this.h0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.h0);
            this.h0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                q0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
            alertDialog$Builder.j(qo6.M0(2131746865, null), new i1f(this));
            alertDialog$Builder.g(qo6.M0(2131751695, null), null);
            int i2 = ord.F5;
            alertDialog$Builder.l(2131624137, 72, ord.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            ze9 ze9Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(ze9Var);
            this.X.addPrimaryClipChangedListener(ze9Var);
        }
        s0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(ord.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{ord.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                ord.B1(getThemedColor(ord.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        an.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        w0();
    }

    public final void p0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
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
            pxe.V0(getParentActivity(), this.currentAccount, wallettransaction, new yy1(this, cVar, user, str, (byte) 2), new sib(this, (byte) 17), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        x51 b0 = x51.b0(this);
        if (str2 == null) {
            str2 = qo6.M0(2131742615, null);
        }
        b0.f0(str2, false);
    }

    public final void q0() {
        if (getParentActivity() != null && this.h0 == null && this.T != null) {
            an.x1(this.R);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.h0 = zg9.k(this, this.T, new vb((byte) 15), new g1f(this, (byte) 0), new h1f(this, (byte) 0));
            }
        }
    }

    public final void r0(String str) {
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
                    if (m0(b2) && (((r = zfe.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = zfe.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
                    if (m0(user) && hashSet.add(Long.valueOf(user.id))) {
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

    public final void s0(boolean z) {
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

    public final void u0(String str, TLRPC.User user) {
        String str2;
        c1f c1fVar;
        if (this.e == null) {
            if (user != null) {
                c1fVar = new c1f(user);
            } else {
                c1f c1fVar2 = new c1f(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.H;
                } else {
                    str2 = null;
                }
                c1fVar2.I0(str2);
                c1fVar = c1fVar2;
            }
            presentFragment(c1fVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.d0.setLoading(true);
            c F = c.F(this.currentAccount);
            mn7 mn7Var = new mn7(this, F, user, (byte) 21);
            if (user != null) {
                F.q0(user, new en7(this, mn7Var, (byte) 22));
            } else {
                mn7Var.a(str);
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
            wi0.i(zaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), an.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(an.M(14.0f), an.M(10.0f), an.M(14.0f), an.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = an.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(d93.h).start();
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
                l0(this.S, z3, z);
            }
            if (this.V != z2 || !z) {
                this.V = z2;
                l0(this.T, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            if (this.U) {
                this.S.measure(0, 0);
                M = this.S.getMeasuredWidth() + an.M(70.0f);
            } else {
                if (this.V) {
                    f = 60.0f;
                } else {
                    f = 8.0f;
                }
                M = an.M(f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
