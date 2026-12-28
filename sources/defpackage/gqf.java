package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class gqf {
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
    public final tm c;
    public float c0;
    public final ImageReceiver d;
    public final hqf d0;
    public final eqf e;
    public final eqf f;
    public final eqf g;
    public final eqf h;
    public final eqf i;
    public final eqf j;
    public final eqf k;
    public final eqf l;
    public final eqf m;
    public final eqf n;
    public final eqf o;
    public final eqf p;
    public final eqf q;
    public final eqf r;
    public final eqf[] s;
    public final rpc t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public gqf(hqf hqfVar, TL_wallet.nftItem nftitem) {
        e eVar = hqfVar.a;
        this.d0 = hqfVar;
        this.c = new tm(this, hqfVar, (byte) 6);
        this.d = new ImageReceiver(hqfVar.Q);
        eqf eqfVar = new eqf(0.0f, 900.0f, 0.86f);
        this.e = eqfVar;
        eqf eqfVar2 = new eqf(0.0f, 900.0f, 0.86f);
        this.f = eqfVar2;
        eqf eqfVar3 = new eqf(1.0f, 420.0f, 0.78f);
        this.g = eqfVar3;
        eqf eqfVar4 = new eqf(1.0f, 700.0f, 0.9f);
        this.h = eqfVar4;
        eqf eqfVar5 = new eqf(0.0f, 700.0f, 0.9f);
        this.i = eqfVar5;
        eqf eqfVar6 = new eqf(0.0f, 380.0f, 0.82f);
        this.j = eqfVar6;
        eqf eqfVar7 = new eqf(0.0f, 30.0f, 1.0f);
        this.k = eqfVar7;
        eqf eqfVar8 = new eqf(0.0f, 520.0f, 0.62f);
        this.l = eqfVar8;
        eqf eqfVar9 = new eqf(0.0f, 300.0f, 1.0f);
        this.m = eqfVar9;
        eqf eqfVar10 = new eqf(0.0f, 150.0f, 0.82f);
        this.n = eqfVar10;
        eqf eqfVar11 = new eqf(0.0f, 150.0f, 0.82f);
        this.o = eqfVar11;
        eqf eqfVar12 = new eqf(0.0f, 240.0f, 1.0f);
        this.p = eqfVar12;
        eqf eqfVar13 = new eqf(0.0f, 700.0f, 1.0f);
        this.q = eqfVar13;
        eqf eqfVar14 = new eqf(1.0f, 260.0f, 1.0f);
        this.r = eqfVar14;
        this.s = new eqf[]{eqfVar, eqfVar2, eqfVar3, eqfVar4, eqfVar5, eqfVar6, eqfVar7, eqfVar8, eqfVar9, eqfVar10, eqfVar11, eqfVar12, eqfVar13, eqfVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<fpc> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            fpc fpcVar = arrayList.get(i);
            i++;
            fpc fpcVar2 = fpcVar;
            if (fpcVar2 instanceof rpc) {
                this.t = (rpc) fpcVar2;
            }
            if (fpcVar2 instanceof xpc) {
                this.d.b0(yt5.b(((xpc) fpcVar2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        fqf fqfVar = new fqf(this, (byte) 0);
        tm tmVar = this.c;
        tmVar.k1 = fqfVar;
        this.d.k1 = fqfVar;
        tmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        tm tmVar2 = this.c;
        tmVar2.y0 = false;
        tmVar2.L(1);
        this.c.b0(yt5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (hqfVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        hqf hqfVar = this.d0;
        RectF rectF = hqfVar.I;
        tm tmVar = this.c;
        Bitmap m = tmVar.m();
        if (m != null && !m.isRecycled()) {
            pa9 x = tmVar.x();
            if (x == null) {
                i = 0;
            } else {
                i = x.e0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == m && this.E == i) {
                return this.u;
            }
            this.G = m;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(m, (Rect) null, rectF, hqfVar.H);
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
            js3 js3Var = hsf.a;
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
        js3 js3Var2 = hsf.a;
        if (js3Var2 == null) {
            js3Var2 = new js3("walletStickerOutline", true);
            hsf.a = js3Var2;
        }
        js3Var2.postRunnable(new qea(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
