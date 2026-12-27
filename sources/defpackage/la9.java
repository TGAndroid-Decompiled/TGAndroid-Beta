package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;
public class la9 extends pm2 implements a38 {
    public final PointF B0;
    public final int C0;
    public final a D0;
    public boolean E0;
    public boolean F0;
    public final oo9 G0;
    public final ka9 H0;
    public long I0;
    public TLRPC.ChatFull J0;
    public final ha9 K0;
    public boolean L0;
    public boolean M0;
    public final boolean N0;
    public oz5 O0;
    public final int P0;
    Path Q0;
    public final RectF R0;
    public final float[] S0;
    public oz5 T0;
    public oz5 U0;
    public jie V0;
    public tp7 W0;
    public final ArrayList X0;
    public final ArrayList Y0;
    public final ArrayList Z0;
    public final ArrayList a1;
    public final ArrayList b1;
    public final ArrayList c1;
    public final ArrayList d1;
    public final ArrayList e1;
    public final ArrayList f1;
    public int g1;
    public final SparseArray h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public yu8 l1;
    public boolean m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public da9 t1;
    public oz5 u1;
    public oz5 v1;

    public la9(Context context, long j, a aVar, c79 c79Var, n79 n79Var, ha9 ha9Var, da9 da9Var) {
        super(context);
        int i;
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i2 = mfe.w0;
        this.P0 = i2;
        this.Q0 = new Path();
        this.R0 = new RectF();
        this.S0 = new float[8];
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new ArrayList();
        this.h1 = new SparseArray();
        this.i1 = true;
        this.n1 = -1;
        this.o1 = -1;
        this.t1 = da9Var;
        if (da9Var == null) {
            i = 0;
        } else {
            i = da9Var.n;
        }
        setPadding(0, 0, 0, i);
        if (da9Var != null) {
            da9Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.N0 = true;
        this.I0 = j;
        this.G0 = c79Var;
        this.D0 = aVar;
        ka9 ka9Var = new ka9(this, getContext(), n79Var);
        this.H0 = ka9Var;
        setAdapter((om2) ka9Var);
        this.C0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.K0 = ha9Var;
        b(new fa9((o79) this));
        e38.f(i2).b(this, e38.d0);
        e38.f(i2).b(this, e38.a2);
        e38.f(i2).b(this, e38.Z1);
        e38.f(i2).b(this, e38.e0);
        e38.f(i2).b(this, e38.k3);
        tp7 W0 = kq7.w1(i2).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new rp7(W0, (byte) 0));
    }

    public final void A(oz5 oz5Var, oz5 oz5Var2) {
        this.T0 = oz5Var;
        this.Y0.add(0, null);
        this.X0.add(0, null);
        this.b1.add(0, oz5Var);
        this.c1.add(0, oz5Var2);
        this.d1.add(0, null);
        this.a1.add(0, null);
        this.Z0.add(0, null);
        this.e1.add(0, -1);
        this.f1.add(0, Float.valueOf(0.0f));
        this.H0.g();
        L();
        this.u1 = oz5Var;
        this.v1 = oz5Var2;
    }

    public final void B(float f, int i) {
        float f2;
        int i2 = this.n1;
        float f3 = 0.0f;
        if (i2 >= 0 || this.o1 >= 0) {
            if (i2 < 0) {
                i2 = this.o1;
            }
            int k = this.H0.k(i);
            if (this.m1) {
                k--;
            }
            if (k == i2) {
                f2 = 1.0f - f;
            } else if (getRealCount() > 0 && (k - 1) % getRealCount() == i2) {
                f2 = (1.0f - f) - 1.0f;
            } else if (getRealCount() > 0 && (k + 1) % getRealCount() == i2) {
                f2 = (1.0f - f) + 1.0f;
            } else {
                f2 = 0.0f;
            }
            if (f2 > 1.0f) {
                f2 = 2.0f - f2;
            }
            f3 = Utilities.i(f2, 1.0f, 0.0f);
        }
        setCustomAvatarProgress(f3);
    }

    public final oz5 C(oz5 oz5Var, oz5 oz5Var2) {
        ArrayList arrayList;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (oz5Var == null) {
            return null;
        }
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                arrayList = this.c1;
            } else {
                arrayList = this.b1;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                oz5 oz5Var3 = (oz5) arrayList.get(i2);
                if (oz5Var3 != null && (tL_fileLocationToBeDeprecated = oz5Var3.f) != null) {
                    int i3 = oz5Var3.a;
                    if (i3 == oz5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = oz5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (oz5) this.a1.get(i2);
                        }
                    }
                    if (i3 == oz5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = oz5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (oz5) this.a1.get(i2);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final oz5 D(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b1;
            if (i < arrayList.size()) {
                oz5 oz5Var = (oz5) this.a1.get(i);
                if (oz5Var != null) {
                    return oz5Var;
                }
                return (oz5) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final View E(int i) {
        ka9 ka9Var = this.H0;
        if (ka9Var != null) {
            ArrayList arrayList = ka9Var.c;
            if (arrayList.size() > i && i >= 0) {
                ia9 ia9Var = (ia9) arrayList.get(i);
                ja9 ja9Var = ia9Var.b;
                if (ja9Var == null) {
                    return ia9Var.c;
                }
                return ja9Var;
            }
            return null;
        }
        return null;
    }

    public final TLRPC.Photo F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Z0;
            if (i < arrayList.size()) {
                return (TLRPC.Photo) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final oz5 G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b1;
            if (i < arrayList.size()) {
                return (oz5) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean H(jie jieVar, oz5 oz5Var, oz5 oz5Var2, boolean z) {
        tp7 tp7Var;
        int i;
        tp7 tp7Var2;
        int i2 = 0;
        if (oz5Var != null && oz5Var2 != null && this.g1 == 0) {
            oz5 oz5Var3 = this.T0;
            ArrayList arrayList = this.b1;
            if (oz5Var3 == null || oz5Var3.f.local_id != oz5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                ka9 ka9Var = this.H0;
                if (!isEmpty) {
                    this.T0 = oz5Var;
                    if (z && (tp7Var2 = this.W0) != null) {
                        tp7Var2.f();
                        tp7 tp7Var3 = this.W0;
                        int currentItem = getCurrentItem();
                        if (ka9Var != null) {
                            i2 = ka9Var.j();
                        }
                        tp7Var3.b(currentItem - i2, true);
                    }
                    return true;
                } else if (z && (tp7Var = this.W0) != null) {
                    tp7Var.f();
                    tp7 tp7Var4 = this.W0;
                    int currentItem2 = getCurrentItem();
                    if (ka9Var != null) {
                        i = ka9Var.j();
                    } else {
                        i = 0;
                    }
                    tp7Var4.b(currentItem2 - i, true);
                }
            }
            if (arrayList.isEmpty()) {
                this.T0 = oz5Var;
                this.U0 = oz5Var2;
                this.V0 = jieVar;
                this.Y0.add(null);
                this.X0.add(null);
                arrayList.add(oz5Var);
                this.c1.add(oz5Var2);
                this.d1.add(jieVar);
                this.a1.add(null);
                this.Z0.add(null);
                this.e1.add(-1);
                this.f1.add(null);
                getAdapter().g();
                L();
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        int realPosition = getRealPosition();
        if (this.m1) {
            if (realPosition != 0) {
                realPosition--;
            } else {
                return false;
            }
        }
        if (realPosition >= 0) {
            ArrayList arrayList = this.a1;
            if (realPosition < arrayList.size() && arrayList.get(realPosition) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean J() {
        int realPosition;
        vg0 currentItemView;
        if (this.m1) {
            realPosition = getRealPosition() - 1;
        } else {
            realPosition = getRealPosition();
        }
        if (this.a1.get(realPosition) != null && (currentItemView = getCurrentItemView()) != null) {
            fo l = currentItemView.getImageReceiver().l();
            if (l == null || !l.s()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K() {
        this.t1 = null;
        int i = this.P0;
        e38.f(i).n(this, e38.d0);
        e38.f(i).n(this, e38.a2);
        e38 f = e38.f(i);
        int i2 = e38.Z1;
        f.n(this, i2);
        e38.f(i).n(this, i2);
        e38.f(i).n(this, e38.e0);
        e38.f(i).n(this, e38.k3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof vg0) {
                vg0 vg0Var = (vg0) childAt;
                if (vg0Var.getImageReceiver().q0 != null) {
                    Drawable s = vg0Var.getImageReceiver().s();
                    if (s instanceof fo) {
                        ((fo) s).w(vg0Var);
                    }
                }
            }
        }
    }

    public final void L() {
        x(this.H0.j(), false);
    }

    public final void M(long j, boolean z) {
        if (this.I0 == j && !z) {
            L();
            return;
        }
        this.j1 = true;
        this.X0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.a1.clear();
        this.b1.clear();
        this.c1.clear();
        this.e1.clear();
        this.f1.clear();
        this.H0.g();
        x(0, false);
        this.s1 = 0;
        this.O0 = null;
        this.T0 = null;
        this.I0 = j;
        tp7 W0 = kq7.w1(this.P0).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new rp7(W0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.q1 = i;
        this.r1 = i2;
        ka9 ka9Var = this.H0;
        if (ka9Var != null) {
            ArrayList arrayList = ka9Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ia9) arrayList.get(i3)).c != null) {
                    ga9 ga9Var = ((ia9) arrayList.get(i3)).c;
                    int i4 = this.q1;
                    int i5 = this.r1;
                    ga9Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(oz5 oz5Var, float f) {
        if (oz5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b1;
                if (i >= arrayList.size()) {
                    break;
                } else if (arrayList.get(i) == oz5Var) {
                    this.f1.set(i, Float.valueOf(f));
                    SparseArray sparseArray = this.h1;
                    if (sparseArray.get(i) != null) {
                        ((RadialProgress2) sparseArray.get(i)).n(true, f);
                    }
                } else {
                    i++;
                }
            }
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                getChildAt(i2).invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tp7 tp7Var;
        int i3;
        TLRPC.User user;
        ArrayList arrayList;
        oz5 oz5Var;
        int i4;
        boolean z;
        boolean z2;
        int i5;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        oz5 oz5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        TLRPC.PhotoSize photoSize;
        boolean z3;
        boolean z4;
        TLRPC.User user2;
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i8 = e38.k3;
        ArrayList arrayList5 = this.Y0;
        ArrayList arrayList6 = this.X0;
        if (i == i8) {
            tp7 tp7Var2 = (tp7) objArr[0];
            if (this.W0 == tp7Var2) {
                ArrayList arrayList7 = new ArrayList(tp7Var2.b);
                if (!arrayList7.isEmpty() || !tp7Var2.c) {
                    this.n1 = -1;
                    this.o1 = -1;
                    int i9 = this.P0;
                    TLRPC.User b2 = kq7.w1(i9).b2(Long.valueOf(this.I0));
                    TLRPC.UserFull c2 = kq7.w1(i9).c2(this.I0);
                    if (c2 != null && (photo = c2.personal_photo) != null) {
                        arrayList7.add(0, photo);
                        this.n1 = 0;
                    }
                    if (b2 != null && b2.self && zfe.s(c2)) {
                        arrayList7.add(c2.fallback_photo);
                        this.o1 = arrayList7.size() - 1;
                    }
                    arrayList5.clear();
                    arrayList6.clear();
                    ArrayList arrayList8 = this.b1;
                    arrayList8.clear();
                    ArrayList arrayList9 = this.a1;
                    arrayList9.clear();
                    ArrayList arrayList10 = this.c1;
                    arrayList10.clear();
                    ArrayList arrayList11 = this.d1;
                    arrayList11.clear();
                    ArrayList arrayList12 = this.Z0;
                    arrayList12.clear();
                    ArrayList arrayList13 = this.e1;
                    arrayList13.clear();
                    ArrayList arrayList14 = this.f1;
                    arrayList14.clear();
                    if (dm3.y(this.I0)) {
                        TLRPC.Chat O0 = kq7.w1(i9).O0(Long.valueOf(-this.I0));
                        oz5Var = oz5.m(i9, 0, O0);
                        arrayList = arrayList8;
                        if (oz5Var != null) {
                            arrayList.add(oz5Var);
                            user = b2;
                            arrayList10.add(oz5.m(i9, 1, O0));
                            arrayList11.add(null);
                            arrayList5.add(null);
                            TLRPC.ChatFull chatFull = this.J0;
                            if (chatFull != null && hk4.X(oz5Var.f, chatFull.chat_photo)) {
                                arrayList12.add(this.J0.chat_photo);
                                if (!this.J0.chat_photo.video_sizes.isEmpty()) {
                                    TLRPC.VideoSize z8 = hk4.z(1000, this.J0.chat_photo.video_sizes);
                                    arrayList9.add(oz5.j(z8, this.J0.chat_photo));
                                    z7 = false;
                                    arrayList6.add(hk4.t(null, z8));
                                } else {
                                    z7 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                }
                            } else {
                                z7 = false;
                                arrayList12.add(null);
                                arrayList6.add(null);
                                arrayList9.add(null);
                            }
                            arrayList13.add(num2);
                            arrayList14.add(z7);
                        } else {
                            user = b2;
                        }
                    } else {
                        user = b2;
                        arrayList = arrayList8;
                        oz5Var = null;
                    }
                    int i10 = 0;
                    while (true) {
                        int size = arrayList7.size();
                        i4 = i9;
                        z = this.N0;
                        if (i10 >= size) {
                            break;
                        }
                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList7.get(i10);
                        if (photo2 != null && !(photo2 instanceof TLRPC.TL_photoEmpty) && (arrayList4 = photo2.sizes) != null) {
                            i6 = i10;
                            arrayList2 = arrayList7;
                            ArrayList arrayList15 = arrayList14;
                            TLRPC.PhotoSize y = hk4.y(arrayList4, 50, false, null, false);
                            int size2 = photo2.sizes.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size2) {
                                    break;
                                }
                                TLRPC.PhotoSize photoSize2 = photo2.sizes.get(i11);
                                TLRPC.PhotoSize photoSize3 = y;
                                if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                    y = photoSize2;
                                    break;
                                } else {
                                    i11++;
                                    y = photoSize3;
                                }
                            }
                            if (oz5Var != null) {
                                int size3 = photo2.sizes.size();
                                int i12 = 0;
                                while (i12 < size3) {
                                    TLRPC.FileLocation fileLocation = photo2.sizes.get(i12).location;
                                    int i13 = size3;
                                    if (fileLocation != null) {
                                        int i14 = fileLocation.local_id;
                                        i7 = i12;
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = oz5Var.f;
                                        oz5Var2 = oz5Var;
                                        if (i14 == tL_fileLocationToBeDeprecated.local_id) {
                                            num = num2;
                                            if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                                arrayList12.set(0, photo2);
                                                if (!photo2.video_sizes.isEmpty()) {
                                                    arrayList9.set(0, oz5.j(hk4.z(1000, photo2.video_sizes), photo2));
                                                }
                                                arrayList3 = arrayList15;
                                            } else {
                                                i12 = i7 + 1;
                                                num2 = num;
                                                size3 = i13;
                                                oz5Var = oz5Var2;
                                            }
                                        }
                                    } else {
                                        i7 = i12;
                                        oz5Var2 = oz5Var;
                                    }
                                    num = num2;
                                    i12 = i7 + 1;
                                    num2 = num;
                                    size3 = i13;
                                    oz5Var = oz5Var2;
                                }
                            }
                            oz5Var2 = oz5Var;
                            num = num2;
                            TLRPC.PhotoSize y2 = hk4.y(photo2.sizes, 640, false, null, false);
                            if (y2 != null) {
                                int i15 = photo2.dc_id;
                                if (i15 != 0) {
                                    TLRPC.FileLocation fileLocation2 = y2.location;
                                    fileLocation2.dc_id = i15;
                                    fileLocation2.file_reference = photo2.file_reference;
                                }
                                oz5 i16 = oz5.i(y2, photo2);
                                if (i16 != null) {
                                    oz5 oz5Var3 = this.T0;
                                    if (oz5Var3 != null && oz5Var3.s == i16.s && !z && this.I0 != mfe.h(i4).e()) {
                                        arrayList5.add(null);
                                        arrayList.add(this.T0);
                                        oz5 oz5Var4 = this.U0;
                                        if (oz5Var4 == null) {
                                            oz5Var4 = oz5.i(y, photo2);
                                        }
                                        arrayList10.add(oz5Var4);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            TLRPC.VideoSize z9 = hk4.z(1000, photo2.video_sizes);
                                            TLRPC.VideoSize U = hk4.U(photo2);
                                            if (U != null) {
                                                user2 = user;
                                                if (user != null && user2.premium) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                arrayList11.add(new jie(U, z6, 2));
                                                z5 = false;
                                                arrayList9.add(null);
                                                arrayList6.add(null);
                                            } else {
                                                user2 = user;
                                                z5 = false;
                                                arrayList11.add(null);
                                                arrayList9.add(oz5.j(z9, photo2));
                                                arrayList6.add(hk4.t(null, z9));
                                            }
                                        } else {
                                            user2 = user;
                                            z5 = false;
                                            arrayList11.add(this.V0);
                                            arrayList9.add(null);
                                            arrayList6.add(null);
                                        }
                                        arrayList12.add(z5);
                                        arrayList13.add(num);
                                        arrayList3 = arrayList15;
                                        arrayList3.add(z5);
                                        user = user2;
                                    } else {
                                        TLRPC.User user3 = user;
                                        arrayList.add(i16);
                                        if (y instanceof TLRPC.TL_photoStrippedSize) {
                                            photoSize = y2;
                                        } else {
                                            photoSize = y;
                                        }
                                        arrayList5.add(hk4.t(null, photoSize));
                                        arrayList10.add(oz5.i(y, photo2));
                                        if (!photo2.video_sizes.isEmpty()) {
                                            TLRPC.VideoSize z10 = hk4.z(1000, photo2.video_sizes);
                                            TLRPC.VideoSize U2 = hk4.U(photo2);
                                            if (U2 != null) {
                                                if (user3 != null && user3.premium) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                user = user3;
                                                arrayList11.add(new jie(U2, z4, 2));
                                                z3 = false;
                                                arrayList9.add(null);
                                                arrayList6.add(null);
                                            } else {
                                                user = user3;
                                                z3 = false;
                                                arrayList11.add(null);
                                                arrayList9.add(oz5.j(z10, photo2));
                                                arrayList6.add(hk4.t(null, z10));
                                            }
                                        } else {
                                            user = user3;
                                            z3 = false;
                                            arrayList9.add(null);
                                            arrayList6.add(null);
                                            arrayList11.add(null);
                                        }
                                        arrayList12.add(photo2);
                                        arrayList13.add(Integer.valueOf(y2.size));
                                        arrayList3 = arrayList15;
                                        arrayList3.add(z3);
                                    }
                                }
                            }
                            arrayList3 = arrayList15;
                        } else {
                            i6 = i10;
                            arrayList2 = arrayList7;
                            arrayList3 = arrayList14;
                            oz5Var2 = oz5Var;
                            num = num2;
                            arrayList12.add(null);
                            arrayList.add(null);
                            arrayList10.add(null);
                            arrayList11.add(null);
                            arrayList5.add(null);
                            arrayList9.add(null);
                            arrayList6.add(null);
                            arrayList13.add(num);
                            arrayList3.add(null);
                        }
                        i10 = i6 + 1;
                        arrayList14 = arrayList3;
                        num2 = num;
                        i9 = i4;
                        arrayList7 = arrayList2;
                        oz5Var = oz5Var2;
                    }
                    int size4 = arrayList10.size();
                    if (size4 > 1) {
                        int i17 = 0;
                        while (true) {
                            if (size4 > 2) {
                                i5 = 2;
                            } else {
                                i5 = 1;
                            }
                            if (i17 >= i5) {
                                break;
                            }
                            hk4.I(i4).Y((oz5) arrayList10.get(i17 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                            i17++;
                        }
                    }
                    getAdapter().g();
                    boolean z11 = this.L0;
                    if (z) {
                        if (!z11 || this.j1) {
                            L();
                        }
                    } else if (!z11 || this.j1) {
                        L();
                        getAdapter().g();
                        B(0.0f, getRealPosition());
                    }
                    if (this.o1 < 0 && this.n1 < 0) {
                        z2 = false;
                        B(0.0f, 0);
                    } else {
                        z2 = false;
                    }
                    this.j1 = z2;
                    ha9 ha9Var = this.K0;
                    if (ha9Var != null) {
                        ha9Var.c();
                    }
                    oz5 oz5Var5 = this.u1;
                    if (oz5Var5 != null) {
                        A(oz5Var5, this.v1);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int i18 = e38.a2;
        SparseArray sparseArray = this.h1;
        if (i == i18) {
            String str = (String) objArr[0];
            for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                String str2 = (String) arrayList6.get(i19);
                if (str2 == null) {
                    str2 = (String) arrayList5.get(i19);
                }
                if (str2 != null && TextUtils.equals(str, str2)) {
                    RadialProgress2 radialProgress2 = (RadialProgress2) sparseArray.get(i19);
                    if (radialProgress2 != null) {
                        radialProgress2.n(true, 1.0f);
                    }
                    invalidate();
                }
            }
        } else if (i == e38.Z1) {
            String str3 = (String) objArr[0];
            for (int i20 = 0; i20 < arrayList5.size(); i20++) {
                String str4 = (String) arrayList6.get(i20);
                if (str4 == null) {
                    str4 = (String) arrayList5.get(i20);
                }
                if (str4 != null && TextUtils.equals(str3, str4)) {
                    RadialProgress2 radialProgress22 = (RadialProgress2) sparseArray.get(i20);
                    if (radialProgress22 != null) {
                        radialProgress22.n(true, Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue())));
                    }
                    invalidate();
                }
            }
        } else if (i == e38.e0 && this.g1 == 0 && (tp7Var = this.W0) != null) {
            tp7Var.f();
            tp7 tp7Var3 = this.W0;
            int currentItem = getCurrentItem();
            ka9 ka9Var = this.H0;
            if (ka9Var != null) {
                i3 = ka9Var.j();
            } else {
                i3 = 0;
            }
            tp7Var3.b(currentItem - i3, true);
        }
    }

    public da9 getBlurDrawer() {
        return this.t1;
    }

    public float getCurrentItemProgress() {
        fo l;
        vg0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (l = currentItemView.getImageReceiver().l()) == null) {
            return 0.0f;
        }
        return l.n();
    }

    public vg0 getCurrentItemView() {
        ka9 ka9Var = this.H0;
        if (ka9Var != null) {
            ArrayList arrayList = ka9Var.c;
            if (!arrayList.isEmpty()) {
                return ((ia9) arrayList.get(getCurrentItem())).c;
            }
            return null;
        }
        return null;
    }

    public long getDialogId() {
        return this.I0;
    }

    public int getRealCount() {
        int size = this.Z0.size();
        if (this.m1) {
            return size + 1;
        }
        return size;
    }

    public int getRealPosition() {
        return this.H0.k(getCurrentItem());
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.G0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        da9 da9Var = this.t1;
        if (da9Var != null) {
            da9Var.setTranslationY(getHeight() - this.t1.getMeasuredHeight());
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        da9 da9Var = this.t1;
        if (da9Var != null) {
            da9Var.K = true;
            da9Var.postInvalidateOnAnimation();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        da9 da9Var = this.t1;
        if (da9Var != null) {
            da9Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(fo foVar) {
        ka9 ka9Var;
        if (foVar != null && (ka9Var = this.H0) != null) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if ((childAt instanceof vg0) && ka9Var.k(ka9Var.d.indexOf(childAt)) == 0) {
                    vg0 vg0Var = (vg0) childAt;
                    fo l = vg0Var.getImageReceiver().l();
                    if (l != foVar) {
                        if (l != null) {
                            l.w(vg0Var);
                        }
                        vg0Var.setImageDrawable(foVar);
                        foVar.f(this);
                        foVar.V = true;
                    }
                }
            }
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.J0 = chatFull;
        ArrayList arrayList = this.Z0;
        if (!arrayList.isEmpty() && arrayList.get(0) == null && this.J0 != null) {
            ArrayList arrayList2 = this.b1;
            if (arrayList2.get(0) != null && hk4.X(((oz5) arrayList2.get(0)).f, this.J0.chat_photo)) {
                arrayList.set(0, this.J0.chat_photo);
                boolean isEmpty = this.J0.chat_photo.video_sizes.isEmpty();
                ArrayList arrayList3 = this.X0;
                ArrayList arrayList4 = this.a1;
                if (!isEmpty) {
                    TLRPC.VideoSize z = hk4.z(1000, this.J0.chat_photo.video_sizes);
                    arrayList4.set(0, oz5.j(z, this.J0.chat_photo));
                    arrayList3.set(0, hk4.t(null, z));
                    ha9 ha9Var = this.K0;
                    if (ha9Var != null) {
                        ha9Var.c();
                    }
                } else {
                    arrayList4.set(0, null);
                    arrayList3.add(0, null);
                }
                this.f1.set(0, null);
                this.H0.g();
            }
        }
    }

    public void setCreateThumbFromParent(boolean z) {
        this.i1 = z;
    }

    public void setData(long j) {
        M(j, false);
    }

    public void setHasActiveVideo(boolean z) {
        this.m1 = z;
    }

    public void setImagesLayerNum(int i) {
        this.p1 = i;
    }

    public void setInvalidateWithParent(boolean z) {
        this.k1 = z;
    }

    public void setParentAvatarImage(vg0 vg0Var) {
        ka9 ka9Var = this.H0;
        if (ka9Var != null) {
            ka9Var.g = vg0Var;
        }
    }

    public void setPinchToZoomHelper(yu8 yu8Var) {
        this.l1 = yu8Var;
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        da9 da9Var = this.t1;
        if (da9Var != null) {
            da9Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public la9(Activity activity, a aVar, oo9 oo9Var, ke0 ke0Var) {
        super(activity);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = mfe.w0;
        this.P0 = i;
        this.Q0 = new Path();
        this.R0 = new RectF();
        this.S0 = new float[8];
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new ArrayList();
        this.h1 = new SparseArray();
        this.i1 = true;
        this.n1 = -1;
        this.o1 = -1;
        setOffscreenPageLimit(2);
        this.t1 = null;
        this.N0 = false;
        this.G0 = oo9Var;
        ConnectionsManager.generateClassGuid();
        this.D0 = aVar;
        this.C0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.K0 = ke0Var;
        b(new ea9(this));
        ka9 ka9Var = new ka9(this, getContext(), null);
        this.H0 = ka9Var;
        setAdapter((om2) ka9Var);
        e38.f(i).b(this, e38.d0);
        e38.f(i).b(this, e38.a2);
        e38.f(i).b(this, e38.Z1);
        e38.f(i).b(this, e38.e0);
        e38.f(i).b(this, e38.k3);
        this.W0 = null;
    }
}
