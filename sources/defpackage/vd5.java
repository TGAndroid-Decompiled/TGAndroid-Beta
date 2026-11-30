package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vd5 extends e implements ap7, xo5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public TLRPC.InputFile G;
    public TLRPC.InputFile H;
    public TLRPC.VideoSize I;
    public String J;
    public double K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public yo5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public j49 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public pe4 Y;
    public ud5 Z;
    public td5 a;
    public l99 b;
    public su3 c;
    public mb0 d;
    public b81 e;
    public fi1 f;
    public AnimatorSet h;
    public gi1 n;
    public final rb0 r;
    public FrameLayout s;
    public wq4 w;
    public m8 x;
    public Drawable y;

    public vd5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new rb0((kqb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void G(float f) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(f);
    }

    @Override
    public final void N(boolean z, boolean z2) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(0.0f);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    public final String a0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.H6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(rg7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    public final void c0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (z2) {
            this.h = new AnimatorSet();
            if (z) {
                this.n.setVisibility(0);
                AnimatorSet animatorSet2 = this.h;
                fi1 fi1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(fi1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                fi1 fi1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fi1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new dg4((byte) 6, this, z));
            this.h.start();
            return;
        }
        fi1 fi1Var3 = this.f;
        if (z) {
            fi1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        fi1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ce7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof zd5) {
                            ((zd5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ep7.S) {
            this.W = 0;
            this.N = false;
            wq4 wq4Var = this.w;
            if (wq4Var != null) {
                wq4Var.f(false, true);
            }
            su3 su3Var = this.c;
            if (su3Var != null) {
                su3Var.setEnabled(true);
            }
        } else if (i == ep7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ud5 ud5Var = this.Z;
            if (ud5Var != null) {
                ud5Var.a(this, longValue);
            } else {
                ep7.f(this.currentAccount).k(ep7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cv1(bundle), true);
            }
            if (this.G != null || this.H != null || this.I != null) {
                getMessagesController().z(longValue, null, this.G, this.H, this.I, this.K, this.J, this.E, this.F, null);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.O.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.O.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oi));
        arrayList.add(new prb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Pi));
        arrayList.add(new prb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        arrayList.add(new prb(this.b, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.Ri));
        return arrayList;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.O.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.c;
        if (su3Var != null && su3Var.e) {
            if (z) {
                su3Var.k(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        vd5 vd5Var;
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.R);
        ep7.f(this.currentAccount).b(this, ep7.S);
        yo5 yo5Var = new yo5(2, true, true);
        this.O = yo5Var;
        yo5Var.a = this;
        yo5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = a2f.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            vd5Var = this;
            rg7.a0(this.currentAccount).a.c(new d75(vd5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                vd5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        } else {
            vd5Var = this;
        }
        vd5Var.X = vd5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.R);
        ep7.f(this.currentAccount).n(this, ep7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.o();
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.r();
        }
        this.O.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.O.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.s();
        }
        td5 td5Var = this.a;
        if (td5Var != null) {
            td5Var.f();
        }
        this.O.k();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            wq4 wq4Var = this.w;
            if (wq4Var != null) {
                wq4Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            l99 l99Var = this.b;
            if (l99Var != null) {
                l99Var.A1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            su3 su3Var = this.c;
            if (su3Var != null && su3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(pqb.G6));
                this.c.getEditText().u(getThemedColor(pqb.k6), getThemedColor(pqb.l6), getThemedColor(pqb.p7));
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            mu3 mu3Var = this.c.a;
            mu3Var.requestFocus();
            gl.F3(mu3Var);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.O;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            su3 su3Var = this.c;
            if (su3Var != null) {
                su3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.O;
        if (yo5Var != null && (str = yo5Var.f) != null) {
            bundle.putString("path", str);
        }
        su3 su3Var = this.c;
        if (su3Var != null) {
            String obj = su3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void S() {
    }
}
