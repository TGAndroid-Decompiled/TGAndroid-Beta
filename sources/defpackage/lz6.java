package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class lz6 extends rq {
    public static final int n0 = 0;
    public final Context H;
    public boolean I;
    public boolean J;
    public long K;
    public final c1 L;
    public RecyclerView M;
    public jz6 N;
    public kz6 O;
    public HashMap P;
    public xz6 Q;
    public HashMap R;
    public boolean S;
    public boolean T;
    public boolean U;
    public ImageButton V;
    public Button W;
    public ImageView X;
    public View Y;
    public ImageView Z;
    public TextView a0;
    public TextView b0;
    public String c0;
    public nw3 d0;
    public final ny6 e0;
    public final zz6 f;
    public MediaDescriptionCompat f0;
    public cz6 g0;
    public final cy6 h;
    public Bitmap h0;
    public Uri i0;
    public boolean j0;
    public Bitmap k0;
    public int l0;
    public final boolean m0;
    public rz6 n;
    public xz6 r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final ArrayList y;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    public lz6(android.content.Context r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz6.<init>(android.content.Context):void");
    }

    public final void e(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            xz6 xz6Var = (xz6) list.get(size);
            if (xz6Var.d() || !xz6Var.g || !xz6Var.h(this.n) || this.r == xz6Var) {
                list.remove(size);
            }
        }
    }

    public final void f() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.f0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        cz6 cz6Var = this.g0;
        if (cz6Var == null) {
            bitmap2 = this.h0;
            uri2 = this.i0;
        } else {
            Bitmap bitmap3 = cz6Var.a;
            uri2 = cz6Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap && (bitmap2 != null || Objects.equals(uri2, uri))) {
            return;
        }
        cz6 cz6Var2 = this.g0;
        if (cz6Var2 != null) {
            cz6Var2.cancel(true);
        }
        cz6 cz6Var3 = new cz6(this);
        this.g0 = cz6Var3;
        cz6Var3.execute(new Void[0]);
    }

    public final void h(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        nw3 nw3Var = this.d0;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        ny6 ny6Var = this.e0;
        if (nw3Var != null) {
            nw3Var.d0(ny6Var);
            this.d0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.J) {
            return;
        }
        nw3 nw3Var2 = new nw3(this.H, mediaSessionCompat$Token);
        this.d0 = nw3Var2;
        nw3Var2.b0(ny6Var);
        MediaMetadata metadata = ((a) this.d0.b).a.getMetadata();
        if (metadata != null) {
            cu cuVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            mediaMetadataCompat.b = metadata;
        } else {
            mediaMetadataCompat = null;
        }
        if (mediaMetadataCompat != null) {
            mediaDescriptionCompat = mediaMetadataCompat.a();
        }
        this.f0 = mediaDescriptionCompat;
        f();
        k();
    }

    public final void i(rz6 rz6Var) {
        if (rz6Var != null) {
            if (!this.n.equals(rz6Var)) {
                this.n = rz6Var;
                if (this.J) {
                    zz6 zz6Var = this.f;
                    cy6 cy6Var = this.h;
                    zz6Var.h(cy6Var);
                    zz6Var.a(rz6Var, cy6Var, 1);
                    l();
                    return;
                }
                return;
            }
            return;
        }
        qf6.j("selector must not be null");
    }

    public final void j() {
        int a;
        Context context = this.H;
        int i = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = u3i.a(context);
        }
        if (context.getResources().getBoolean(2131034115)) {
            i = -2;
        }
        getWindow().setLayout(a, i);
        this.h0 = null;
        this.i0 = null;
        f();
        k();
        n();
    }

    public final void k() {
        boolean z;
        CharSequence charSequence;
        Bitmap bitmap;
        if (this.Q == null && !this.S) {
            z = !this.I;
        } else {
            z = true;
        }
        if (z) {
            this.U = true;
            return;
        }
        this.U = false;
        if (!this.r.g() || this.r.d()) {
            dismiss();
        }
        CharSequence charSequence2 = null;
        if (this.j0 && (((bitmap = this.k0) == null || !bitmap.isRecycled()) && this.k0 != null)) {
            this.Z.setVisibility(0);
            this.Z.setImageBitmap(this.k0);
            this.Z.setBackgroundColor(this.l0);
            this.Y.setVisibility(0);
            Bitmap bitmap2 = this.k0;
            RenderScript create = RenderScript.create(this.H);
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap2);
            Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createTyped);
            Bitmap copy = bitmap2.copy(bitmap2.getConfig(), true);
            createTyped.copyTo(copy);
            createFromBitmap.destroy();
            createTyped.destroy();
            create2.destroy();
            create.destroy();
            this.X.setImageBitmap(copy);
        } else {
            Bitmap bitmap3 = this.k0;
            if (bitmap3 != null && bitmap3.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.k0);
            }
            this.Z.setVisibility(8);
            this.Y.setVisibility(8);
            this.X.setImageBitmap(null);
        }
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.f0;
        if (mediaDescriptionCompat == null) {
            charSequence = null;
        } else {
            charSequence = mediaDescriptionCompat.b;
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.f0;
        if (mediaDescriptionCompat2 != null) {
            charSequence2 = mediaDescriptionCompat2.c;
        }
        boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
        TextView textView = this.a0;
        if (!isEmpty) {
            textView.setText(charSequence);
        } else {
            textView.setText(this.c0);
        }
        TextView textView2 = this.b0;
        if (!isEmpty2) {
            textView2.setText(charSequence2);
            this.b0.setVisibility(0);
            return;
        }
        textView2.setVisibility(8);
    }

    public final void l() {
        ArrayList arrayList = this.s;
        arrayList.clear();
        ArrayList arrayList2 = this.w;
        arrayList2.clear();
        ArrayList arrayList3 = this.x;
        arrayList3.clear();
        arrayList.addAll(DesugarCollections.unmodifiableList(this.r.v));
        wz6 wz6Var = this.r.a;
        zz6.b();
        for (xz6 xz6Var : DesugarCollections.unmodifiableList(wz6Var.b)) {
            ej4 b = this.r.b(xz6Var);
            if (b != null) {
                nz6 nz6Var = (nz6) b.b;
                if (nz6Var != null && nz6Var.d) {
                    arrayList2.add(xz6Var);
                }
                if (nz6Var != null && nz6Var.e) {
                    arrayList3.add(xz6Var);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        ey6 ey6Var = ey6.d;
        Collections.sort(arrayList, ey6Var);
        Collections.sort(arrayList2, ey6Var);
        Collections.sort(arrayList3, ey6Var);
        this.N.G();
    }

    public final void n() {
        boolean z;
        if (this.J) {
            if (SystemClock.uptimeMillis() - this.K >= 300) {
                if (this.Q == null && !this.S) {
                    z = !this.I;
                } else {
                    z = true;
                }
                if (z) {
                    this.T = true;
                    return;
                }
                this.T = false;
                if (!this.r.g() || this.r.d()) {
                    dismiss();
                }
                this.K = SystemClock.uptimeMillis();
                this.N.F();
                return;
            }
            c1 c1Var = this.L;
            c1Var.removeMessages(1);
            c1Var.sendEmptyMessageAtTime(1, this.K + 300);
        }
    }

    public final void o() {
        if (this.T) {
            n();
        }
        if (this.U) {
            k();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        this.f.a(this.n, this.h, 1);
        l();
        h(zz6.e());
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(2131492922);
        View decorView = getWindow().getDecorView();
        Context context = this.H;
        if (v3i.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        ImageButton imageButton = (ImageButton) findViewById(2131296520);
        this.V = imageButton;
        imageButton.setColorFilter(-1);
        this.V.setOnClickListener(new bz6(this, (byte) 0));
        Button button = (Button) findViewById(2131296536);
        this.W = button;
        button.setTextColor(-1);
        this.W.setOnClickListener(new bz6(this, (byte) 1));
        this.N = new jz6(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296526);
        this.M = recyclerView;
        recyclerView.setAdapter(this.N);
        this.M.setLayoutManager(new l86());
        this.O = new kz6(this);
        this.P = new HashMap();
        this.R = new HashMap();
        this.X = (ImageView) findViewById(2131296528);
        this.Y = findViewById(2131296529);
        this.Z = (ImageView) findViewById(2131296527);
        TextView textView = (TextView) findViewById(2131296531);
        this.a0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(2131296530);
        this.b0 = textView2;
        textView2.setTextColor(-1);
        this.c0 = context.getResources().getString(2131689638);
        this.I = true;
        j();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        this.f.h(this.h);
        this.L.removeCallbacksAndMessages(null);
        h(null);
    }
}
