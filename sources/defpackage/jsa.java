package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public abstract class jsa extends mra {
    public final HashSet l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public TextPaint p3;
    public StaticLayout q3;
    public float r3;
    public float s3;
    public slc t3;
    public int u3;
    public final ArrayList v3;

    public jsa(Context context) {
        super(context, null);
        this.l3 = new HashSet();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.v3 = new ArrayList();
    }

    public abstract boolean H1();

    public boolean I1() {
        return true;
    }

    public boolean J1() {
        return true;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jsa.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        of9 movingAdapter = getMovingAdapter();
        if (J1() && getAdapter() == movingAdapter && H1() && (view instanceof wsa)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public int getAnimateToColumnsCount() {
        return 3;
    }

    public float getChangeColumnsProgress() {
        return 0.0f;
    }

    public int getColumnsCount() {
        return 3;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    public of9 getMovingAdapter() {
        return null;
    }

    public int getPinchCenterPosition() {
        return 0;
    }

    public of9 getSupportingAdapter() {
        return null;
    }

    public mra getSupportingListView() {
        return null;
    }

    public void G1(wsa wsaVar) {
    }

    public jsa(Context context, cyb cybVar) {
        super(context, cybVar);
        this.l3 = new HashSet();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.v3 = new ArrayList();
    }
}
