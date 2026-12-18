package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class df9 extends FrameLayout implements r18 {
    public static final long[] O = {5449505950283078474L, 5420315771991497307L, 5373141891321699086L, 5373026167722876724L, 5435957248314579621L, 5440354006335495210L, 5436040291507247633L, 5445284980978621387L, 5442983582882601962L, 5409008750893734809L, 5371017798065592581L, 5472030678633684592L, 5467583879948803288L, 5471952986970267163L, 5415696465945173620L, 5397915559037785261L, 5283020991981693429L, 5283051451889756068L, 5282816560128336499L, 5465449362807070392L, 5470012829983580233L};
    public static final PorterDuffColorFilter P = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    public TLRPC.TL_messages_stickerSet H;
    public boolean I;
    public boolean J;
    public final HashSet K;
    public final HashSet L;
    public ArrayList M;
    public boolean N;
    public final int a;
    public final qf9 b;
    public final ye9 c;
    public final tg5 d;
    public final we9 e;
    public final f87 f;
    public final cf9 h;
    public final ArrayList n;
    public int r;
    public int s;
    public boolean w;
    public final boolean x;
    public int y;

    public df9(Activity activity, int i, qf9 qf9Var) {
        super(activity);
        rf9 rf9Var = (rf9) this;
        we9 we9Var = new we9(rf9Var);
        this.e = we9Var;
        this.n = new ArrayList();
        this.r = 7;
        this.y = -1711276033;
        this.K = new HashSet();
        this.L = new HashSet();
        this.a = i;
        this.b = qf9Var;
        this.x = ztc.h(i).p();
        ?? bn9Var = new bn9(activity, null);
        this.c = bn9Var;
        tg5 tg5Var = new tg5(this.r);
        this.d = tg5Var;
        tg5Var.O = new ws0(rf9Var, (byte) 14);
        bn9Var.setLayoutManager(tg5Var);
        f87 f87Var = new f87(bn9Var, tg5Var);
        this.f = f87Var;
        f87Var.i = new w14(rf9Var, (byte) 2);
        bn9Var.setAdapter(we9Var);
        bn9Var.setSelectorDrawableColor(0);
        bn9Var.setOnItemClickListener(new qo4(qf9Var, (byte) 29));
        bn9Var.setItemAnimator(null);
        bn9Var.setOverScrollMode(2);
        bn9Var.setVerticalScrollBarEnabled(false);
        bn9Var.setClipToPadding(false);
        bn9Var.l(new xu7(rf9Var, (byte) 10));
        addView((View) bn9Var, zdf.c(-1.0f, -1));
        cf9 cf9Var = new cf9(rf9Var, activity);
        this.h = cf9Var;
        addView(cf9Var, zdf.e(-1, 36, 48));
        e();
    }

    public static void b(Canvas canvas, Drawable drawable) {
        boolean d = d(drawable);
        if (d) {
            drawable.setColorFilter(P);
        }
        drawable.draw(canvas);
        if (d) {
            drawable.setColorFilter(null);
        }
    }

    public static boolean d(Drawable drawable) {
        if ((drawable instanceof rm) && ug7.G4(((rm) drawable).e)) {
            return true;
        }
        return false;
    }

    public final ArrayList a() {
        String[] split;
        if (this.M == null) {
            this.M = new ArrayList();
            for (String str : ep7.s1(this.a).d4.getString("qrAppliedEmoji", "").split(",")) {
                try {
                    if (!str.isEmpty()) {
                        this.M.add(Long.valueOf(Long.parseLong(str)));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return this.M;
    }

    public final int c() {
        int U;
        ye9 ye9Var = this.c;
        int paddingTop = ye9Var.getPaddingTop();
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < ye9Var.getChildCount(); i3++) {
            View childAt = ye9Var.getChildAt(i3);
            this.d.getClass();
            int y = nn9.y(childAt);
            if (y >= paddingTop && y < i && (U = RecyclerView.U(childAt)) != -1) {
                i2 = U;
                i = y;
            }
        }
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.z0 && objArr.length > 0) {
            Object obj = objArr[0];
            if ((obj instanceof Integer) && ((Integer) obj).intValue() != 5) {
                return;
            }
        }
        e();
    }

    public final void e() {
        String str;
        String str2;
        long j;
        long j2;
        long j3;
        ArrayList<TLRPC.TL_stickerPack> arrayList;
        ArrayList<Long> arrayList2;
        ArrayList<TLRPC.Document> arrayList3;
        int i;
        int i2;
        boolean z;
        ArrayList arrayList4;
        int i3;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList5;
        int i4 = this.a;
        l47 d0 = l47.d0(i4);
        ArrayList<af9> arrayList6 = this.n;
        arrayList6.clear();
        ArrayList arrayList7 = new ArrayList();
        ArrayList t0 = d0.t0(5);
        int size = t0.size();
        int i5 = 0;
        while (true) {
            str = "application/x-tgsticker";
            if (i5 >= size) {
                break;
            }
            Object obj = t0.get(i5);
            i5++;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null && tL_messages_stickerSet.documents != null) {
                ArrayList arrayList8 = new ArrayList();
                ArrayList<TLRPC.Document> arrayList9 = tL_messages_stickerSet.documents;
                int size2 = arrayList9.size();
                int i6 = 0;
                while (i6 < size2) {
                    TLRPC.Document document2 = arrayList9.get(i6);
                    i6++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null && "application/x-tgsticker".equals(document3.mime_type)) {
                        arrayList8.add(document3);
                    }
                }
                if (!arrayList8.isEmpty()) {
                    arrayList7.add(new af9(2, tL_messages_stickerSet.set.title, arrayList8));
                }
            }
        }
        if (this.H == null && !this.I) {
            this.I = true;
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            TLRPC.TL_messages_stickerSet m0 = l47.d0(i4).m0(tL_inputStickerSetShortName, null, false, true, new hi7(this, (byte) 21));
            if (m0 != null && (arrayList5 = m0.documents) != null && !arrayList5.isEmpty()) {
                this.H = m0;
            }
        }
        ArrayList arrayList10 = new ArrayList(21);
        HashSet hashSet = this.L;
        hashSet.clear();
        if (this.H == null && !this.J) {
            for (int i7 = 0; i7 < 21; i7++) {
                arrayList10.add(new TLRPC.TL_documentEmpty());
            }
            str2 = "application/x-tgsticker";
        } else {
            HashMap hashMap = new HashMap();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.H;
            if (tL_messages_stickerSet2 != null && (arrayList3 = tL_messages_stickerSet2.documents) != null) {
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    TLRPC.Document document4 = arrayList3.get(i8);
                    i8++;
                    TLRPC.Document document5 = document4;
                    String str3 = str;
                    if (document5 != null) {
                        hashMap.put(Long.valueOf(document5.id), document5);
                    }
                    str = str3;
                }
            }
            str2 = str;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.H;
            if (tL_messages_stickerSet3 != null && (arrayList = tL_messages_stickerSet3.packs) != null) {
                int size4 = arrayList.size();
                int i9 = 0;
                while (i9 < size4) {
                    TLRPC.TL_stickerPack tL_stickerPack = arrayList.get(i9);
                    i9++;
                    TLRPC.TL_stickerPack tL_stickerPack2 = tL_stickerPack;
                    if (tL_stickerPack2 != null) {
                        j = 0;
                        String str4 = tL_stickerPack2.emoticon;
                        if (str4 != null && str4.replace("️", "").equals("❄") && (arrayList2 = tL_stickerPack2.documents) != null && !arrayList2.isEmpty()) {
                            j2 = tL_stickerPack2.documents.get(0).longValue();
                            break;
                        }
                    }
                }
            }
            j = 0;
            j2 = 0;
            for (int i10 = 0; i10 < 21; i10++) {
                if (i10 == 4 && j2 != j && hashMap.containsKey(Long.valueOf(j2))) {
                    j3 = j2;
                } else {
                    j3 = O[i10];
                }
                TLRPC.Document document6 = (TLRPC.Document) hashMap.get(Long.valueOf(j3));
                if (document6 == null) {
                    document6 = rm.e(i4, j3);
                }
                if (document6 != null) {
                    arrayList10.add(document6);
                    hashSet.add(Long.valueOf(document6.id));
                } else if (this.K.add(Long.valueOf(j3))) {
                    rm.g(i4).b(j3, new jg7(this, (byte) 1));
                }
            }
        }
        if (!arrayList10.isEmpty()) {
            arrayList6.add(new af9(0, on6.M0(2131746103, null), arrayList10));
        }
        ArrayList arrayList11 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        int i11 = this.r * 3;
        ArrayList a = a();
        int i12 = 0;
        while (i12 < a.size() && arrayList11.size() < i11) {
            long longValue = ((Long) a.get(i12)).longValue();
            int size5 = arrayList10.size();
            int i13 = 0;
            while (true) {
                if (i13 < size5) {
                    Object obj2 = arrayList10.get(i13);
                    i13++;
                    document = (TLRPC.Document) obj2;
                    arrayList4 = a;
                    i3 = i12;
                    if (document.id == longValue) {
                        break;
                    }
                    a = arrayList4;
                    i12 = i3;
                } else {
                    arrayList4 = a;
                    i3 = i12;
                    document = null;
                    break;
                }
            }
            if (document == null) {
                document = rm.e(i4, longValue);
            }
            if (document != null && str2.equals(document.mime_type) && hashSet2.add(Long.valueOf(document.id))) {
                arrayList11.add(document);
            }
            i12 = i3 + 1;
            a = arrayList4;
        }
        int i14 = 0;
        while (true) {
            ArrayList arrayList12 = m14.i;
            if (i14 >= arrayList12.size() || arrayList11.size() >= i11) {
                break;
            }
            String str5 = (String) arrayList12.get(i14);
            if (str5 != null && str5.startsWith("animated_")) {
                try {
                    TLRPC.Document e = rm.e(i4, Long.parseLong(str5.substring(9)));
                    if (e != null && str2.equals(e.mime_type)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && hashSet2.add(Long.valueOf(e.id))) {
                        arrayList11.add(e);
                    }
                } catch (NumberFormatException unused) {
                }
            }
            i14++;
        }
        if (!arrayList11.isEmpty()) {
            i = 1;
            arrayList6.add(new af9(1, on6.M0(2131745967, null), arrayList11));
        } else {
            i = 1;
        }
        arrayList6.addAll(arrayList7);
        int size6 = arrayList6.size();
        int i15 = 0;
        int i16 = 0;
        while (i15 < size6) {
            af9 af9Var = arrayList6.get(i15);
            i15++;
            af9 af9Var2 = af9Var;
            af9Var2.d = i16;
            if (af9Var2.b != null) {
                i2 = i;
            } else {
                i2 = 0;
            }
            i16 += af9Var2.c.size() + i2;
        }
        this.s = i16;
        this.e.f();
        cf9 cf9Var = this.h;
        cf9Var.setSections(arrayList6);
        cf9Var.a(f(c()), false);
    }

    public final int f(int i) {
        ArrayList arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((af9) arrayList.get(size)).d <= i) {
                return size;
            }
        }
        return 0;
    }

    public ye9 getGrid() {
        return this.c;
    }

    public cf9 getTabs() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        v18.f(i).b(this, v18.z0);
        v18.f(i).b(this, v18.D0);
        e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v18.f(i).n(this, v18.z0);
        v18.f(i).n(this, v18.D0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ye9 ye9Var = this.c;
        int max = Math.max(5, ((i - ye9Var.getPaddingLeft()) - ye9Var.getPaddingRight()) / cm.M(46.0f));
        if (max != this.r) {
            this.r = max;
            this.d.x1(max);
            post(new te9(this));
        }
    }

    public void setHeaderColor(int i) {
        if (this.y != i) {
            this.y = i;
            int i2 = 0;
            while (true) {
                ye9 ye9Var = this.c;
                if (i2 < ye9Var.getChildCount()) {
                    View childAt = ye9Var.getChildAt(i2);
                    if (childAt instanceof ze9) {
                        ((ze9) childAt).a.setTextColor(i);
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
