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
public final class svc {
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
    public final tvc d0;
    public final rvc e;
    public final rvc f;
    public final rvc g;
    public final rvc h;
    public final rvc i;
    public final rvc j;
    public final rvc k;
    public final rvc l;
    public final rvc m;
    public final rvc n;
    public final rvc o;
    public final rvc p;
    public final rvc q;
    public final rvc r;
    public final rvc[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public svc(tvc tvcVar, TL_wallet.nftItem nftitem) {
        e eVar = tvcVar.a;
        this.d0 = tvcVar;
        this.c = new ml(this, tvcVar, (byte) 7);
        this.d = new ImageReceiver(tvcVar.N);
        rvc rvcVar = new rvc(0.0f, 900.0f, 0.86f);
        this.e = rvcVar;
        rvc rvcVar2 = new rvc(0.0f, 900.0f, 0.86f);
        this.f = rvcVar2;
        rvc rvcVar3 = new rvc(1.0f, 420.0f, 0.78f);
        this.g = rvcVar3;
        rvc rvcVar4 = new rvc(1.0f, 700.0f, 0.9f);
        this.h = rvcVar4;
        rvc rvcVar5 = new rvc(0.0f, 700.0f, 0.9f);
        this.i = rvcVar5;
        rvc rvcVar6 = new rvc(0.0f, 380.0f, 0.82f);
        this.j = rvcVar6;
        rvc rvcVar7 = new rvc(0.0f, 30.0f, 1.0f);
        this.k = rvcVar7;
        rvc rvcVar8 = new rvc(0.0f, 520.0f, 0.62f);
        this.l = rvcVar8;
        rvc rvcVar9 = new rvc(0.0f, 300.0f, 1.0f);
        this.m = rvcVar9;
        rvc rvcVar10 = new rvc(0.0f, 150.0f, 0.82f);
        this.n = rvcVar10;
        rvc rvcVar11 = new rvc(0.0f, 150.0f, 0.82f);
        this.o = rvcVar11;
        rvc rvcVar12 = new rvc(0.0f, 240.0f, 1.0f);
        this.p = rvcVar12;
        rvc rvcVar13 = new rvc(0.0f, 700.0f, 1.0f);
        this.q = rvcVar13;
        rvc rvcVar14 = new rvc(1.0f, 260.0f, 1.0f);
        this.r = rvcVar14;
        this.s = new rvc[]{rvcVar, rvcVar2, rvcVar3, rvcVar4, rvcVar5, rvcVar6, rvcVar7, rvcVar8, rvcVar9, rvcVar10, rvcVar11, rvcVar12, rvcVar13, rvcVar14};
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
                this.d.d0(io5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        lvb lvbVar = new lvb(this, (byte) 18);
        ml mlVar = this.c;
        mlVar.h1 = lvbVar;
        this.d.h1 = lvbVar;
        mlVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        ml mlVar2 = this.c;
        mlVar2.v0 = false;
        mlVar2.M(1);
        this.c.d0(io5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (tvcVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        tvc tvcVar = this.d0;
        RectF rectF = tvcVar.F;
        ml mlVar = this.c;
        Bitmap n = mlVar.n();
        if (n != null && !n.isRecycled()) {
            j49 y = mlVar.y();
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
            this.x.drawBitmap(n, (Rect) null, rectF, tvcVar.E);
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
            ep3 ep3Var = mxc.a;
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
        ep3 ep3Var2 = mxc.a;
        if (ep3Var2 == null) {
            ep3Var2 = new ep3("walletStickerOutline", true);
            mxc.a = ep3Var2;
        }
        ep3Var2.postRunnable(new k9a(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 14));
    }
}
