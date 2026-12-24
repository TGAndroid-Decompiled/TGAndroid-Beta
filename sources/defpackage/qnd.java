package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class qnd extends Fragment implements ka6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final cp8 a = new cp8();

    @Override
    public final void a(String str, ga6 ga6Var) {
        this.a.a(str, ga6Var);
    }

    @Override
    public final ga6 b(Class cls, String str) {
        return (ga6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (ga6 ga6Var : ((Map) this.a.b).values()) {
            ga6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (ga6 ga6Var : ((Map) this.a.b).values()) {
            ga6Var.onActivityResult(i, i2, intent);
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
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 5;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 3;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onResume();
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
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 2;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 4;
        for (ga6 ga6Var : ((Map) cp8Var.b).values()) {
            ga6Var.onStop();
        }
    }
}
