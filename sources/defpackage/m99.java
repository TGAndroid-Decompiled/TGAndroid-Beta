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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class m99 extends FrameLayout implements ax7 {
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
    public final y99 b;
    public final h99 c;
    public final pd5 d;
    public final f99 e;
    public final t37 f;
    public final l99 h;
    public final ArrayList n;
    public int r;
    public int s;
    public boolean w;
    public final boolean x;
    public int y;

    public m99(Activity activity, int i, y99 y99Var) {
        super(activity);
        z99 z99Var = (z99) this;
        f99 f99Var = new f99(z99Var);
        this.e = f99Var;
        this.n = new ArrayList();
        this.r = 7;
        this.y = -1711276033;
        this.K = new HashSet();
        this.L = new HashSet();
        this.a = i;
        this.b = y99Var;
        this.x = t9f.h(i).p();
        ?? ch9Var = new ch9(activity, null);
        this.c = ch9Var;
        pd5 pd5Var = new pd5(this.r);
        this.d = pd5Var;
        pd5Var.O = new ts0(z99Var, (byte) 15);
        ch9Var.setLayoutManager(pd5Var);
        t37 t37Var = new t37(ch9Var, pd5Var);
        this.f = t37Var;
        t37Var.i = new yz3(z99Var, (byte) 3);
        ch9Var.setAdapter(f99Var);
        ch9Var.setSelectorDrawableColor(0);
        ch9Var.setOnItemClickListener(new c99(y99Var, (byte) 0));
        ch9Var.setItemAnimator(null);
        ch9Var.setOverScrollMode(2);
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setClipToPadding(false);
        ch9Var.l(new xd7(z99Var, (byte) 12));
        addView((View) ch9Var, euh.c(-1.0f, -1));
        l99 l99Var = new l99(z99Var, activity);
        this.h = l99Var;
        addView(l99Var, euh.e(-1, 36, 48));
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
        if ((drawable instanceof cn) && dc7.P4(((cn) drawable).e)) {
            return true;
        }
        return false;
    }

    public final ArrayList a() {
        String[] split;
        if (this.M == null) {
            this.M = new ArrayList();
            for (String str : mk7.w1(this.a).d4.getString("qrAppliedEmoji", "").split(",")) {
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
        h99 h99Var = this.c;
        int paddingTop = h99Var.getPaddingTop();
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < h99Var.getChildCount(); i3++) {
            View childAt = h99Var.getChildAt(i3);
            this.d.getClass();
            int y = nh9.y(childAt);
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
        if (i == ex7.z0 && objArr.length > 0) {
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
        ArrayList<iuc> arrayList;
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
        zz6 e0 = zz6.e0(i4);
        ArrayList<j99> arrayList6 = this.n;
        arrayList6.clear();
        ArrayList arrayList7 = new ArrayList();
        ArrayList u0 = e0.u0(5);
        int size = u0.size();
        int i5 = 0;
        while (true) {
            str = "application/x-tgsticker";
            if (i5 >= size) {
                break;
            }
            Object obj = u0.get(i5);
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
                    arrayList7.add(new j99(2, tL_messages_stickerSet.set.title, arrayList8));
                }
            }
        }
        if (this.H == null && !this.I) {
            this.I = true;
            ?? tLObject = new TLObject();
            tLObject.short_name = "RestrictedEmoji";
            TLRPC.TL_messages_stickerSet n0 = zz6.e0(i4).n0(tLObject, null, false, true, new mc7(this, (byte) 22));
            if (n0 != null && (arrayList5 = n0.documents) != null && !arrayList5.isEmpty()) {
                this.H = n0;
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
                    iuc iucVar = arrayList.get(i9);
                    i9++;
                    iuc iucVar2 = iucVar;
                    if (iucVar2 != null) {
                        j = 0;
                        String str4 = iucVar2.emoticon;
                        if (str4 != null && str4.replace("️", "").equals("❄") && (arrayList2 = iucVar2.documents) != null && !arrayList2.isEmpty()) {
                            j2 = iucVar2.documents.get(0).longValue();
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
                    document6 = cn.e(i4, j3);
                }
                if (document6 != null) {
                    arrayList10.add(document6);
                    hashSet.add(Long.valueOf(document6.id));
                } else if (this.K.add(Long.valueOf(j3))) {
                    cn.g(i4).b(j3, new tb7(this, (byte) 1));
                }
            }
        }
        if (!arrayList10.isEmpty()) {
            arrayList6.add(new j99(0, fj6.M0(2131746028, null), arrayList10));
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
                document = cn.e(i4, longValue);
            }
            if (document != null && str2.equals(document.mime_type) && hashSet2.add(Long.valueOf(document.id))) {
                arrayList11.add(document);
            }
            i12 = i3 + 1;
            a = arrayList4;
        }
        int i14 = 0;
        while (true) {
            ArrayList arrayList12 = oz3.i;
            if (i14 >= arrayList12.size() || arrayList11.size() >= i11) {
                break;
            }
            String str5 = (String) arrayList12.get(i14);
            if (str5 != null && str5.startsWith("animated_")) {
                try {
                    TLRPC.Document e = cn.e(i4, Long.parseLong(str5.substring(9)));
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
            arrayList6.add(new j99(1, fj6.M0(2131745892, null), arrayList11));
        } else {
            i = 1;
        }
        arrayList6.addAll(arrayList7);
        int size6 = arrayList6.size();
        int i15 = 0;
        int i16 = 0;
        while (i15 < size6) {
            j99 j99Var = arrayList6.get(i15);
            i15++;
            j99 j99Var2 = j99Var;
            j99Var2.d = i16;
            if (j99Var2.b != null) {
                i2 = i;
            } else {
                i2 = 0;
            }
            i16 += j99Var2.c.size() + i2;
        }
        this.s = i16;
        this.e.f();
        l99 l99Var = this.h;
        l99Var.setSections(arrayList6);
        l99Var.a(f(c()), false);
    }

    public final int f(int i) {
        ArrayList arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((j99) arrayList.get(size)).d <= i) {
                return size;
            }
        }
        return 0;
    }

    public h99 getGrid() {
        return this.c;
    }

    public l99 getTabs() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ex7.f(i).b(this, ex7.z0);
        ex7.f(i).b(this, ex7.D0);
        e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ex7.f(i).n(this, ex7.z0);
        ex7.f(i).n(this, ex7.D0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h99 h99Var = this.c;
        int max = Math.max(5, ((i - h99Var.getPaddingLeft()) - h99Var.getPaddingRight()) / nm.M(46.0f));
        if (max != this.r) {
            this.r = max;
            this.d.x1(max);
            post(new b99(this));
        }
    }

    public void setHeaderColor(int i) {
        if (this.y != i) {
            this.y = i;
            int i2 = 0;
            while (true) {
                h99 h99Var = this.c;
                if (i2 < h99Var.getChildCount()) {
                    View childAt = h99Var.getChildAt(i2);
                    if (childAt instanceof i99) {
                        ((i99) childAt).a.setTextColor(i);
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
