package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class ncd extends Fragment implements d56 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ah8 a = new ah8();

    @Override
    public final void a(String str, z46 z46Var) {
        this.a.a(str, z46Var);
    }

    @Override
    public final z46 b(Class cls, String str) {
        return (z46) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (z46 z46Var : ((Map) this.a.b).values()) {
            z46Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (z46 z46Var : ((Map) this.a.b).values()) {
            z46Var.onActivityResult(i, i2, intent);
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
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 5;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 3;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onResume();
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
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 2;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 4;
        for (z46 z46Var : ((Map) ah8Var.b).values()) {
            z46Var.onStop();
        }
    }
}
