package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class kv0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public kv0(k61 k61Var, sy0[] sy0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = k61Var;
        this.e = sy0VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                pm.h3(new cv((ww0) obj4, (String) obj, tLObject, jxbVar, this.b, (sw0) obj2, (uw0) obj3));
                return;
            case 1:
                pm.h3(new rg(tLObject, this.b, (bf) obj4, (Context) obj, (wue) obj2, (cg5) obj3));
                return;
            case 2:
                pm.h3(new rg((ed2) obj4, this.b, tLObject, (wt0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                pm.h3(new cv(jxbVar, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (qo1) obj3));
                return;
            case 4:
                pm.h3(new cv((bf) obj4, (t11) obj, tLObject, this.b, (Activity) obj2, (f2c) obj3, jxbVar));
                return;
            case 5:
                String str = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj4, tLObject, (t11) obj2, jxbVar, (gg7) obj3, this.b, (String) obj, (byte) 9));
                return;
            case 6:
                String str2 = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj4, jxbVar, tLObject, (m2c) obj2, (b36) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj4, jxbVar, tLObject, this.b, (bf) obj2, (b36) obj3, (String) obj));
                return;
            case 8:
                pm.h3(new cv((z47) obj4, this.b, (ArrayList) obj, (bm6) obj2, jxbVar, tLObject, (gg7) obj3));
                return;
            case 9:
                pm.h3(new rg(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (ft1) obj2, (fo5) obj3, (byte) 9));
                return;
            case 10:
                pm.h3(new rg((do8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (uoc) obj3, (byte) 10));
                return;
            case 11:
                pm.h3(new rg((k61) obj4, tLObject, (sy0[]) obj, (wue) obj2, this.b, (m7e) obj3));
                return;
            case 12:
                pm.h3(new ua7((k61) obj4, (sy0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 29));
                return;
            case 13:
                pm.h3(new cv((bf) obj4, tLObject, this.b, (TLRPC.Document) obj, jxbVar, this.e, (ole) obj3));
                return;
            default:
                pm.h3(new rg((tab) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public kv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public kv0(k61 k61Var, sy0[] sy0VarArr, wue wueVar, int i, m7e m7eVar) {
        this.a = (byte) 11;
        this.c = k61Var;
        this.d = sy0VarArr;
        this.e = wueVar;
        this.b = i;
        this.f = m7eVar;
    }

    public kv0(tab tabVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = tabVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public kv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public kv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public kv0(LaunchActivity launchActivity, int i, bf bfVar, b36 b36Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = bfVar;
        this.f = b36Var;
        this.d = str;
    }

    public kv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
