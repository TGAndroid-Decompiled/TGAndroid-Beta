package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class qhd extends Fragment implements s76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final jl8 a = new jl8();

    @Override
    public final void a(String str, o76 o76Var) {
        this.a.a(str, o76Var);
    }

    @Override
    public final o76 b(Class cls, String str) {
        return (o76) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (o76 o76Var : ((Map) this.a.b).values()) {
            o76Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (o76 o76Var : ((Map) this.a.b).values()) {
            o76Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 5;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 3;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 2;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 4;
        for (o76 o76Var : ((Map) jl8Var.b).values()) {
            o76Var.onStop();
        }
    }
}
