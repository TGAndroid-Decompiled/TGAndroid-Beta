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
public final class g97 extends er {
    public static final int n0 = 0;
    public final Context H;
    public boolean I;
    public boolean J;
    public long K;
    public final c1 L;
    public RecyclerView M;
    public e97 N;
    public f97 O;
    public HashMap P;
    public t97 Q;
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
    public aj4 d0;
    public final i87 e0;
    public final v97 f;
    public MediaDescriptionCompat f0;
    public x87 g0;
    public final w77 h;
    public Bitmap h0;
    public Uri i0;
    public boolean j0;
    public Bitmap k0;
    public int l0;
    public final boolean m0;
    public n97 n;
    public t97 r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final ArrayList y;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    public g97(android.content.Context r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g97.<init>(android.content.Context):void");
    }

    public final void e(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            t97 t97Var = (t97) list.get(size);
            if (t97Var.d() || !t97Var.g || !t97Var.h(this.n) || this.r == t97Var) {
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
        x87 x87Var = this.g0;
        if (x87Var == null) {
            bitmap2 = this.h0;
            uri2 = this.i0;
        } else {
            Bitmap bitmap3 = x87Var.a;
            uri2 = x87Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap && (bitmap2 != null || Objects.equals(uri2, uri))) {
            return;
        }
        x87 x87Var2 = this.g0;
        if (x87Var2 != null) {
            x87Var2.cancel(true);
        }
        x87 x87Var3 = new x87(this);
        this.g0 = x87Var3;
        x87Var3.execute(new Void[0]);
    }

    public final void h(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        aj4 aj4Var = this.d0;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        i87 i87Var = this.e0;
        if (aj4Var != null) {
            aj4Var.G(i87Var);
            this.d0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.J) {
            return;
        }
        aj4 aj4Var2 = new aj4(this.H, mediaSessionCompat$Token);
        this.d0 = aj4Var2;
        aj4Var2.y(i87Var);
        MediaMetadata metadata = ((a) this.d0.b).a.getMetadata();
        if (metadata != null) {
            ru ruVar = MediaMetadataCompat.d;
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

    public final void i(n97 n97Var) {
        if (n97Var != null) {
            if (!this.n.equals(n97Var)) {
                this.n = n97Var;
                if (this.J) {
                    v97 v97Var = this.f;
                    w77 w77Var = this.h;
                    v97Var.h(w77Var);
                    v97Var.a(n97Var, w77Var, 1);
                    l();
                    return;
                }
                return;
            }
            return;
        }
        wo6.j("selector must not be null");
    }

    public final void j() {
        int a;
        Context context = this.H;
        int i = -1;
        if (!context.getResources().getBoolean(2131034115)) {
            a = -1;
        } else {
            a = zhf.a(context);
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
        s97 s97Var = this.r.a;
        v97.b();
        for (t97 t97Var : DesugarCollections.unmodifiableList(s97Var.b)) {
            ei3 b = this.r.b(t97Var);
            if (b != null) {
                i97 i97Var = (i97) b.a;
                if (i97Var != null && i97Var.d) {
                    arrayList2.add(t97Var);
                }
                if (i97Var != null && i97Var.e) {
                    arrayList3.add(t97Var);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        y77 y77Var = y77.d;
        Collections.sort(arrayList, y77Var);
        Collections.sort(arrayList2, y77Var);
        Collections.sort(arrayList3, y77Var);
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
        h(v97.e());
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(2131492922);
        View decorView = getWindow().getDecorView();
        Context context = this.H;
        if (aif.h(context)) {
            i = 2131099761;
        } else {
            i = 2131099760;
        }
        decorView.setBackgroundColor(context.getColor(i));
        ImageButton imageButton = (ImageButton) findViewById(2131296520);
        this.V = imageButton;
        imageButton.setColorFilter(-1);
        this.V.setOnClickListener(new w87(this, (byte) 0));
        Button button = (Button) findViewById(2131296536);
        this.W = button;
        button.setTextColor(-1);
        this.W.setOnClickListener(new w87(this, (byte) 1));
        this.N = new e97(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296526);
        this.M = recyclerView;
        recyclerView.setAdapter(this.N);
        this.M.setLayoutManager(new di6());
        this.O = new f97(this);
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
