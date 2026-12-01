package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class hyc {
    public int[] A;
    public int[] B;
    public boolean C;
    public boolean D;
    public int E;
    Path F;
    public Bitmap G;
    public byte H;
    public long I;
    public long J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final String a;
    public float a0;
    public TL_wallet.nftItem b;
    public float b0;
    public final ml c;
    public float c0;
    public final ImageReceiver d;
    public final iyc d0;
    public final gyc e;
    public final gyc f;
    public final gyc g;
    public final gyc h;
    public final gyc i;
    public final gyc j;
    public final gyc k;
    public final gyc l;
    public final gyc m;
    public final gyc n;
    public final gyc o;
    public final gyc p;
    public final gyc q;
    public final gyc r;
    public final gyc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public hyc(iyc iycVar, TL_wallet.nftItem nftitem) {
        e eVar = iycVar.a;
        this.d0 = iycVar;
        this.c = new ml(this, iycVar, (byte) 7);
        this.d = new ImageReceiver(iycVar.N);
        gyc gycVar = new gyc(0.0f, 900.0f, 0.86f);
        this.e = gycVar;
        gyc gycVar2 = new gyc(0.0f, 900.0f, 0.86f);
        this.f = gycVar2;
        gyc gycVar3 = new gyc(1.0f, 420.0f, 0.78f);
        this.g = gycVar3;
        gyc gycVar4 = new gyc(1.0f, 700.0f, 0.9f);
        this.h = gycVar4;
        gyc gycVar5 = new gyc(0.0f, 700.0f, 0.9f);
        this.i = gycVar5;
        gyc gycVar6 = new gyc(0.0f, 380.0f, 0.82f);
        this.j = gycVar6;
        gyc gycVar7 = new gyc(0.0f, 30.0f, 1.0f);
        this.k = gycVar7;
        gyc gycVar8 = new gyc(0.0f, 520.0f, 0.62f);
        this.l = gycVar8;
        gyc gycVar9 = new gyc(0.0f, 300.0f, 1.0f);
        this.m = gycVar9;
        gyc gycVar10 = new gyc(0.0f, 150.0f, 0.82f);
        this.n = gycVar10;
        gyc gycVar11 = new gyc(0.0f, 150.0f, 0.82f);
        this.o = gycVar11;
        gyc gycVar12 = new gyc(0.0f, 240.0f, 1.0f);
        this.p = gycVar12;
        gyc gycVar13 = new gyc(0.0f, 700.0f, 1.0f);
        this.q = gycVar13;
        gyc gycVar14 = new gyc(1.0f, 260.0f, 1.0f);
        this.r = gycVar14;
        this.s = new gyc[]{gycVar, gycVar2, gycVar3, gycVar4, gycVar5, gycVar6, gycVar7, gycVar8, gycVar9, gycVar10, gycVar11, gycVar12, gycVar13, gycVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                this.t = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
            }
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                this.d.d0(iq5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        lyb lybVar = new lyb(this, (byte) 17);
        ml mlVar = this.c;
        mlVar.h1 = lybVar;
        this.d.h1 = lybVar;
        mlVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        ml mlVar2 = this.c;
        mlVar2.v0 = false;
        mlVar2.M(1);
        this.c.d0(iq5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (iycVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        iyc iycVar = this.d0;
        RectF rectF = iycVar.F;
        ml mlVar = this.c;
        Bitmap n = mlVar.n();
        if (n != null && !n.isRecycled()) {
            t69 y = mlVar.y();
            if (y == null) {
                i = 0;
            } else {
                i = y.b0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == n && this.E == i) {
                return this.u;
            }
            this.G = n;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(n, (Rect) null, rectF, iycVar.E);
            if (this.C) {
                this.D = true;
            } else {
                c();
            }
            return this.u;
        }
        return this.u;
    }

    public final boolean b() {
        byte b = this.H;
        if (b == 2 || b == 1) {
            return true;
        }
        return false;
    }

    public final void c() {
        int[] iArr;
        boolean z;
        int[] iArr2 = this.y;
        if (iArr2 == null) {
            int[] iArr3 = new int[82944];
            this.y = iArr3;
            this.z = new int[82944];
            this.A = new int[82944];
            aq3 aq3Var = i0d.a;
            this.B = new int[288];
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        this.v.getPixels(iArr, 0, 288, 0, 0, 288, 288);
        this.C = true;
        this.D = false;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr4 = this.y;
        int[] iArr5 = this.z;
        int[] iArr6 = this.A;
        ?? r8 = this.B;
        aq3 aq3Var2 = i0d.a;
        if (aq3Var2 == null) {
            aq3Var2 = new aq3("walletStickerOutline", true);
            i0d.a = aq3Var2;
        }
        aq3Var2.postRunnable(new uba(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
